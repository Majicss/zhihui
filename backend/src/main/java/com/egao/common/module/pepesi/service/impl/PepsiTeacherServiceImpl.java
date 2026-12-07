package com.egao.common.module.pepesi.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.IoUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.egao.common.core.exception.ParameterException;
import com.egao.common.core.utils.ExcelUtils;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.pepesi.entity.PepsiIssues;
import com.egao.common.module.pepesi.entity.PepsiStudent;
import com.egao.common.module.pepesi.entity.PepsiStudentExcel;
import com.egao.common.module.pepesi.entity.PepsiStudentProgress;
import com.egao.common.module.pepesi.entity.vo.PepsiIssuesVO;
import com.egao.common.module.pepesi.entity.vo.PepsiTeacherVO;
import com.egao.common.module.pepesi.mapper.PepsiStudentMapper;
import com.egao.common.module.pepesi.mapper.PepsiStudentProgressMapper;
import com.egao.common.module.pepesi.mapper.PepsiTeacherMapper;
import com.egao.common.module.pepesi.service.PepsiIssuesService;
import com.egao.common.module.pepesi.service.PepsiStudentProgressService;
import com.egao.common.module.pepesi.service.PepsiStudentService;
import com.egao.common.module.pepesi.service.PepsiTeacherService;

import com.egao.common.module.student.entity.Student;
import com.egao.common.module.student.mapper.StudentMapper;
import com.egao.common.module.student.service.StudentService;
import com.egao.common.module.student.service.impl.StudentServiceImpl;
import com.egao.common.module.system.constants.DictConstants;
import com.egao.common.module.system.entity.College;
import com.egao.common.module.system.entity.Dict;
import com.egao.common.module.system.entity.Major;
import com.egao.common.module.system.mapper.CollegeMapper;
import com.egao.common.module.system.mapper.DictMapper;
import com.egao.common.module.system.mapper.MajorMapper;
import com.egao.common.module.system.service.DictService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.OutputStream;
import java.util.*;
import java.util.stream.Collectors;

import static cn.hutool.core.util.NumberUtil.parseInt;
import static cn.hutool.core.util.NumberUtil.roundStr;

/**
 * 管理端学生的一百件事接口实现类
 *
 * @author pyx
 * @date 2021/5/13
 */
@Service
public class PepsiTeacherServiceImpl extends ServiceImpl<PepsiTeacherMapper, Student> implements PepsiTeacherService {
    @Autowired
    private PepsiStudentService pepsiStudentService;
    @Autowired
    private DictService dictService;
    @Autowired
    private CollegeMapper collegeMapper;
    @Autowired
    private MajorMapper majorMapper;
    @Autowired
    private DictMapper dictMapper;
    @Autowired
    private PepsiStudentProgressMapper pepsiStudentProgressMapper;

    @Autowired
    private StudentMapper studentMapper;
    private final Logger logger = LoggerFactory.getLogger(StudentServiceImpl.class.getName());
    @Autowired
    private PepsiStudentProgressService pepsiStudentProgressService;
    @Autowired
    private StudentService studentService;

    @Autowired
    private PepsiStudentMapper pepsiStudentMapper;
    @Autowired
    private PepsiIssuesService pepsiIssuesService;


    @Override
    public List<PepsiTeacherVO> listPage(PageParam<Student> pageParam) {
        Map<String, Object> pageData = pageParam.getPageData();
        QueryWrapper<Student> queryWrapperStudent = getQueryWrapperFromPage(pageData);
        List<Student> students = studentService.page(pageParam, queryWrapperStudent).getRecords();
        return getTeacherVOFromStudents(students,true);

//                return baseMapper.listPage(pageParam);
    }

    private QueryWrapper<Student> getQueryWrapperFromPage( Map<String, Object> pageData){
        if(pageData == null){
            throw new ParameterException("参数错误");
        }
        Integer yearId = parseInt((String) pageData.get("yearId"));
        String collegeCode = (String) pageData.get("collegeCode");
        String majorCode = (String) pageData.get("majorCode");
        String xm = (String) pageData.get("xm");
        String xh = (String) pageData.get("xh");
        String xl = (String) pageData.get("xl");
        if(pageData.get("yearId") == null && collegeCode == null && majorCode == null && xm == null && xh == null && xl == null){
            throw new ParameterException("参数不能都为空");
        }
        QueryWrapper<Student> queryWrapperStudent = new QueryWrapper<Student>()
                .eq("deleted", 0)
                .eq(yearId != null, "year_id", yearId)
                .eq(StrUtil.isNotBlank(collegeCode), "college_code", collegeCode)
                .eq(StrUtil.isNotBlank(majorCode), "major_code", majorCode)
                .eq(StrUtil.isNotBlank(xm), "xm", xm)
                .eq(StrUtil.isNotBlank(xh), "xh", xh)
                .eq(StrUtil.isNotBlank(xl), "xl", xl);
        return queryWrapperStudent;
    }

    private List<PepsiTeacherVO> getTeacherVOFromStudents(List<Student> students, boolean needDetail){

        Map<String, Map<String, String>> nameMaps = new HashMap<>();
        if(needDetail) {
            nameMaps = buildNameMaps(students);
        }
        List<Integer> studentIds = students.stream().map(Student::getId).collect(Collectors.toList());
        Map<Integer,Integer> finishCnts = getAndInitPepsiProgresses(studentIds);

        List<PepsiTeacherVO> pepsiTeacherVOS = new ArrayList<>();
        for (Student student : students) {
            PepsiTeacherVO vo = new PepsiTeacherVO();
            BeanUtil.copyProperties(student, vo);
            vo.setStudentId(student.getId());
            if(needDetail) {
                vo.setCollege((student.getCollegeCode() != null) ? nameMaps.get("collegeNames").get(student.getCollegeCode()) : null);
                vo.setMajor((student.getMajorCode() != null) ? nameMaps.get("majorNames").get(student.getMajorCode()) : null);
                vo.setXl((student.getXl() != null) ? nameMaps.get("xlNames").get(student.getXl()) : null);
            }
            vo.setFinishCount(finishCnts.get(student.getId()));
            vo.setNoFinishCount(100-finishCnts.get(student.getId()));

            pepsiTeacherVOS.add(vo);
        }
        return pepsiTeacherVOS;
    }


    private Map<String, Map<String, String>> buildNameMaps(List<Student> students) {

        List<String> collegeCodes = new ArrayList<>();
        List<String> majorCodes = new ArrayList<>();
        List<String> xls = new ArrayList<>();
        for (Student student : students) {
            if(student.getCollegeCode() != null) {
                collegeCodes.add(student.getCollegeCode());
            }
            if(student.getMajorCode() != null) {
                majorCodes.add(student.getMajorCode());
            }
            if(student.getXl() != null) {
                xls.add(student.getXl());
            }
        }
        Map<String, Map<String, String>> nameMaps = new HashMap<>();

        List<College> colleges = collegeMapper.selectList(new QueryWrapper<College>()
                .in(CollectionUtil.isNotEmpty(collegeCodes), "code", collegeCodes));
        List<Major> majors = majorMapper.selectList(new QueryWrapper<Major>()
                .in(CollectionUtil.isNotEmpty(majorCodes), "code", majorCodes));
        List<Dict> dicts = dictMapper.selectList(new QueryWrapper<Dict>()
                .in(CollectionUtil.isNotEmpty(xls), "value", xls)
                .eq("type", "xl"));

        Map<String, String> collegeNames = colleges.stream()
                .collect(Collectors.toMap(College::getCode, College::getName, (existing, replacement) -> existing));

        Map<String, String> majorNames = majors.stream()
                .collect(Collectors.toMap(Major::getCode, Major::getName, (existing, replacement) -> existing));

        Map<String, String> xlNames = dicts.stream()
                .collect(Collectors.toMap(Dict::getValue, Dict::getLabel, (existing, replacement) -> existing));

        nameMaps.put("collegeNames", collegeNames);
        nameMaps.put("majorNames", majorNames);
        nameMaps.put("xlNames", xlNames);

        return nameMaps;
    }
    private List<PepsiStudentExcel> getPepsiStudentExcelFromStudents(List<Student> students){

        Map<String, Map<String, String>> nameMaps = buildNameMaps(students);
        List<Integer> studentIds = students.stream().map(Student::getId).collect(Collectors.toList());
        Map<Integer,Integer> finishCnts = getAndInitPepsiProgresses(studentIds);


        List<PepsiStudentExcel> pepsiStudentExcels = new ArrayList<>();
        for (Student student : students) {
            PepsiStudentExcel vo = new PepsiStudentExcel();
            BeanUtil.copyProperties(student, vo);
            vo.setYearId(student.getYearId());
            vo.setCollege((student.getCollegeCode() != null) ? nameMaps.get("collegeNames").get(student.getCollegeCode()) : null);
            vo.setMajor((student.getMajorCode() != null) ? nameMaps.get("majorNames").get(student.getMajorCode()) : null);
            vo.setXl((student.getXl() != null)? nameMaps.get("xlNames").get(student.getXl()) : null);
            vo.setFinishCount(finishCnts.get(student.getId()));
            vo.setNoFinishCount(100-finishCnts.get(student.getId()));
            pepsiStudentExcels.add(vo);
        }
        return pepsiStudentExcels;
    }

    private Map<Integer,Integer> getAndInitPepsiProgresses(List<Integer> studentIds) {
        List<Integer> studentIdsCopy = new ArrayList<>(studentIds);
        List<PepsiStudentProgress> existProgresses;
        List<Integer> existStudentIds;
        Map<Integer,Integer> resultMap = new HashMap<>();
        if(CollectionUtil.isEmpty(studentIdsCopy)){
            existProgresses = new ArrayList<>();
            existStudentIds = new ArrayList<>();
        }else {
            existProgresses = pepsiStudentProgressMapper.selectList(new QueryWrapper<PepsiStudentProgress>()
                    .in("student_id", studentIdsCopy)
                    .eq("deleted", 0)
            );
            existStudentIds = existProgresses.stream().map(PepsiStudentProgress::getStudentId).collect(Collectors.toList());
            for(PepsiStudentProgress pepsiStudentProgress : existProgresses){
                resultMap.put(pepsiStudentProgress.getStudentId(),pepsiStudentProgress.getFinishCnt());
            }
        }

        studentIdsCopy.removeAll(existStudentIds);

        Map<Integer,Integer> pepsiFinishCnts = pepsiStudentService.countPepsiByStudentIds(studentIdsCopy);

        List<PepsiStudentProgress> addProgresses = new ArrayList<>();
        for(Integer studentId : studentIdsCopy){
//            Integer finishCount = pepsiStudentService.countPepsiByStudentId(studentId);
            Integer finishCount = pepsiFinishCnts.get(studentId) == null ? 0 : pepsiFinishCnts.get(studentId);
            PepsiStudentProgress pepsiStudentProgress = new PepsiStudentProgress();
            pepsiStudentProgress.setStudentId(studentId);
            pepsiStudentProgress.setFinishCnt(finishCount);
            addProgresses.add(pepsiStudentProgress);
            resultMap.put(studentId,finishCount);
        }
        pepsiStudentProgressService.saveBatch(addProgresses,1000);
        return resultMap;


    }


    @Override
    public JsonResult pepsiStudentData(Integer studentId, Integer finishState) {
        return pepsiStudentService.pepsiData(studentId, finishState);
    }

    @Override
    public void exportExcel(Map<String, Object> page, HttpServletResponse response) {


        Object pageDataObj = page.get("pageData");
        Map<String, Object> pageData;

        if (pageDataObj instanceof Map) {
            pageData = (Map<String, Object>) pageDataObj;
        } else {
            // 可选：记录日志或抛出异常
            logger.error("pageData 类型错误，期望为 Map，实际为: {}", pageDataObj != null ? pageDataObj.getClass().getName() : "null");
            throw new ParameterException("pageData 类型错误");
        }
        QueryWrapper<Student> queryWrapperStudent = getQueryWrapperFromPage(pageData);
        List<Student> students = studentMapper.selectList(queryWrapperStudent);
        List<PepsiStudentExcel> list = getPepsiStudentExcelFromStudents(students);
//        List<PepsiStudentExcel> list = baseMapper.listExcel(page);

        for (PepsiStudentExcel item : list) {
            item.setXb(dictService.cacheLabel(DictConstants.TYPE_XB, item.getXb()));
            item.setXl(dictService.cacheLabel(DictConstants.TYPE_XL, item.getXl()));
        }

        ExcelWriter writer = ExcelUtil.getWriter(true);

        excelAddHeaderAlias(writer);

        writer.write(list, true);

        // 设置列自适应宽 必须在write以后
        ExcelUtils.autoColumnMaxSizeAll(writer.getSheet());

        String fileName = "pepsi-" + DateUtil.format(new Date(), DatePattern.PURE_DATE_PATTERN) + ".xlsx";

        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
        response.setHeader("Content-Disposition", "attachment;filename=" + fileName);

        try {
            OutputStream out = response.getOutputStream();
            writer.flush(out, true);
            writer.close();
            IoUtil.close(out);
        } catch (IOException e) {
            writer.close();
            logger.error("导出失败 - StudentPovertyServiceImpl - exportExcel", e);
        } finally {
            writer.close();
        }
    }

    @Override
    public JsonResult pepsiStatistics(Map<String, Object> page) {
        Object pageDataObj = page.get("pageData");
        Map<String, Object> pageData;

        if (pageDataObj instanceof Map) {
            pageData = (Map<String, Object>) pageDataObj;
        } else {
            // 可选：记录日志或抛出异常
            logger.error("pageData 类型错误，期望为 Map，实际为: {}", pageDataObj != null ? pageDataObj.getClass().getName() : "null");
            return JsonResult.error("参数错误：pageData 类型不匹配");
        }
        QueryWrapper<Student> queryWrapper = getQueryWrapperFromPage(pageData);
        List<Student> students = studentMapper.selectList(queryWrapper);
        if(CollectionUtil.isEmpty(students)){
            JsonResult.error("没有找到相关学生");
        }
        List<PepsiTeacherVO> list = getTeacherVOFromStudents(students,false);
//        List<PepsiTeacherVO> list = baseMapper.pepsiStatistics(page);
        List<Integer> studentIds = students.stream().map(Student::getId).collect(Collectors.toList());



        int upperQuartile = 0;
        int median = 0;
        int lowerQuartile = 0;

        for (PepsiTeacherVO pepsiTeacherVO : list) {
            if (pepsiTeacherVO.getFinishCount() >= 25) {
                upperQuartile++;
            }
            if (pepsiTeacherVO.getFinishCount() >= 50) {
                median++;
            }
            if (pepsiTeacherVO.getFinishCount() >= 75) {
                lowerQuartile++;
            }
        }

        double upperDouble = ((double) upperQuartile / list.size() * 100);
        double medianDouble = ((double) median / list.size() * 100);
        double lowerDouble = ((double) lowerQuartile / list.size() * 100);
        if (upperDouble > 0 && upperDouble < 0.01) {
            upperDouble = 0.01;
        }
        if (medianDouble > 0 && medianDouble < 0.01) {
            medianDouble = 0.01;
        }
        if (lowerDouble > 0 && upperDouble < 0.01) {
            lowerDouble = 0.01;
        }
        String upperStatistics = roundStr(upperDouble, 2);
        String medianStatistics = roundStr(medianDouble, 2);
        String lowerStatistics = roundStr(lowerDouble, 2);


        // 创建QueryWrapper对象，指定查询的实体类
        QueryWrapper<PepsiStudent> queryWrapperPepsiStudent = new QueryWrapper<>();

        queryWrapperPepsiStudent.in(CollectionUtil.isNotEmpty(studentIds), "student_id", studentIds);
        // 1. 设置查询条件：finish_state = 0（对应SQL中的where子句）
        queryWrapperPepsiStudent.eq("finish_state", 0);

        // 2. 指定要查询的字段和聚合函数：pepsi_id和COUNT(*) as count
        // select()方法中写需要查询的字段，多个字段用逗号分隔
        queryWrapperPepsiStudent.select("pepsi_id", "COUNT(*) as count");

        // 3. 设置分组：按pepsi_id分组（对应SQL中的GROUP BY）
        queryWrapperPepsiStudent.groupBy("pepsi_id");

        // 4. 执行查询，使用selectMaps()获取结果（返回Map列表，key为字段名）
        List<Map<String, Object>> completedStudentCnt = pepsiStudentMapper.selectMaps(queryWrapperPepsiStudent);

        Map<Integer,Long> cntMaps = completedStudentCnt.stream()
                .collect(Collectors.toMap(map -> (Integer) map.get("pepsi_id"), map -> (Long) map.get("count")));
        List<PepsiIssues> pepsiIssuesList = pepsiIssuesService.listAll();
        List<PepsiIssues> pepsiIssuesListWithoutRoot = pepsiIssuesList.stream().filter(pepsiIssues -> pepsiIssues.getParentId() != 0).collect(Collectors.toList());

        Map<Integer, PepsiIssuesVO> pepsiIssuesVOMap = pepsiIssuesListWithoutRoot.stream().map(pepsiIssues -> {
            PepsiIssuesVO pepsiIssuesVO = new PepsiIssuesVO();
            BeanUtils.copyProperties(pepsiIssues, pepsiIssuesVO);
            pepsiIssuesVO.setCount(cntMaps.getOrDefault(pepsiIssues.getId(), 0L));
            PepsiIssues parentIssues = pepsiIssuesService.getParentIssues(pepsiIssues.getParentId(), pepsiIssuesList);
            pepsiIssuesVO.setParentTitle(parentIssues == null?"" : parentIssues.getTitle());
            return pepsiIssuesVO;
        }).collect(Collectors.toMap(PepsiIssuesVO::getId, pepsiIssuesVO -> pepsiIssuesVO));



        return JsonResult.ok()
                .put("completedIssuesInfo",pepsiIssuesVOMap )
                .put("upperStatistics", upperStatistics)
                .put("medianStatistics", medianStatistics)
                .put("lowerStatistics", lowerStatistics)
                .put("totalCnt",list.size());
    }

    /**
     * 为导出对象设置别名和排序 排序顺序为add顺序
     *
     * @param writer ExcelWriter
     */
    public void excelAddHeaderAlias(ExcelWriter writer) {
        writer.addHeaderAlias("yearId", "毕业年份");
        writer.addHeaderAlias("xm", "姓名");
        writer.addHeaderAlias("xb", "性别");
        writer.addHeaderAlias("xl", "学历");
        writer.addHeaderAlias("xh", "学号");
        writer.addHeaderAlias("college", "学院");
        writer.addHeaderAlias("major", "专业");
        writer.addHeaderAlias("finishCount", "完成个数");
        writer.addHeaderAlias("noFinishCount", "未完成个数");
        writer.addHeaderAlias("updateTime", "最后一次修改时间");
    }

}
