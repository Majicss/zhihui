package com.egao.common.module.pepesi.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.egao.common.core.exception.BusinessException;
import com.egao.common.core.exception.ParameterException;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.pepesi.constants.PepsiConstants;
import com.egao.common.module.pepesi.entity.PepsiIssues;
import com.egao.common.module.pepesi.entity.PepsiStudent;
import com.egao.common.module.pepesi.entity.PepsiStudentProgress;
import com.egao.common.module.pepesi.entity.vo.PepsiIssuesVO;
import com.egao.common.module.pepesi.mapper.PepsiIssuesMapper;
import com.egao.common.module.pepesi.mapper.PepsiStudentMapper;
import com.egao.common.module.pepesi.mapper.PepsiStudentProgressMapper;
import com.egao.common.module.pepesi.service.PepsiIssuesService;
import com.egao.common.module.pepesi.service.PepsiStudentService;
import com.egao.common.module.student.entity.Student;
import com.egao.common.module.student.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.AsyncResult;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
//import org.springframework.transaction.reactive.TransactionalOperator;

import java.util.*;
import java.util.concurrent.Future;
import java.util.stream.Collectors;

import static com.itextpdf.text.pdf.security.SecurityConstants.Id;
import static java.lang.Integer.parseInt;

/**
 * 百事实现类
 *
 * @author pyx
 */
@Service
public class PepsiIssuesServiceImpl extends ServiceImpl<PepsiIssuesMapper, PepsiIssues> implements PepsiIssuesService {

    @Autowired
    private StudentService studentService;

    @Lazy
    @Autowired
    private PepsiStudentService pepsiStudentService;

    @Autowired
    private PepsiStudentMapper pepsiStudentMapper;

    @Autowired
    private PepsiStudentProgressMapper pepsiStudentProgressMapper;


    @Override
    public List<PepsiIssues> listAll() {
        return baseMapper.selectList(new QueryWrapper<PepsiIssues>());
    }

    //title uploadState parentid
    //仿照这个方法getQueryWrapperFromPage


    @Override
    public List<PepsiIssuesVO> listPage(PageParam<PepsiIssues> pageParam) {
        // 获取分页查询参数
        Map<String, Object> pageData = pageParam.getPageData();

        if (pageData == null) {
            throw new ParameterException("参数错误");
        }

        // 解析查询参数（根据你的需求：title、uploadState、parentId）
        String title = (String) pageData.get("title");
        Integer uploadState = pageData.get("uploadState") == null ? null : parseInt((String) pageData.get("uploadState"));
        String parentId = (String) pageData.get("parentId");


        // 构建查询条件
        QueryWrapper<PepsiIssues> queryWrapper = new QueryWrapper<PepsiIssues>()
                .eq("deleted", 0) // 通用逻辑：排除已删除的数据
                .like(StrUtil.isNotBlank(title), "title", title) // 标题模糊查询
                .eq(uploadState != null, "upload_state", uploadState) // 上传状态精确匹配
                .eq(StrUtil.isNotBlank(parentId), "parent_id", parentId)
                .orderByAsc("parent_id")
                .orderByAsc("sort"); // 父ID精确匹配

        // 执行分页查询
        List<PepsiIssues> issues = page(pageParam, queryWrapper).getRecords();

        List<PepsiIssues> issuesAll = listAll();
        List<PepsiIssuesVO> issuesVOList = issues.stream()
                .map(issue -> {
                    PepsiIssuesVO pepsiIssuesVO = new PepsiIssuesVO();
                    BeanUtil.copyProperties(issue, pepsiIssuesVO);
                    PepsiIssues parentIssues = getParentIssues(issue.getParentId(), issuesAll);
                    pepsiIssuesVO.setParentTitle(parentIssues == null?"" : parentIssues.getTitle());
                    return pepsiIssuesVO;
                })
                .collect(Collectors.toList());


        // 返回成功的JsonResult
        return issuesVOList;
    }


    @Override
    public JsonResult addIssue(PepsiIssuesVO pepsiIssuesVO) {

        // 1. 基础参数校验
        if (pepsiIssuesVO == null) {
            throw new ParameterException("参数不能为空");
        }
        PepsiIssues pepsiIssues = new PepsiIssues();
        BeanUtil.copyProperties(pepsiIssuesVO, pepsiIssues);

        // 2. 保存到数据库
        boolean isSuccess = this.save(pepsiIssues);

        // 3. 返回结果
        if (isSuccess) {
//            addIssues2PepsiStudents(pepsiIssues);
            return JsonResult.ok("新增成功");
        } else {
            return JsonResult.error("新增失败，请稍后重试");
        }

    }

    private void addIssues2PepsiStudents(PepsiIssues pepsiIssues){
        QueryWrapper<PepsiStudent> queryWrapperPepsiStudent = new QueryWrapper<>();
        queryWrapperPepsiStudent.select("student_id");
        queryWrapperPepsiStudent.groupBy("student_id");

        List<Map<String, Object>> studentIdMapper = pepsiStudentMapper.selectMaps(queryWrapperPepsiStudent);
        List<Integer> studentIds = new ArrayList<>();
        for (Map<String, Object> map : studentIdMapper){
            Integer studentId = (Integer) map.get("student_id");
            studentIds.add(studentId);
        }


        // 为每个学生创建与新增任务相关的数据
        //student_id,pepsi_id
        if (CollectionUtil.isNotEmpty(studentIds)) {
            List<PepsiStudent> pepsiStudentList = new ArrayList<>();
            for (Integer studentId : studentIds) {
                PepsiStudent pepsiStudent = new PepsiStudent();
                pepsiStudent.setStudentId(studentId);
                pepsiStudent.setPepsiId(pepsiIssues.getId()); // 使用刚保存的issue ID
                pepsiStudent.setSort(pepsiIssues.getSort());
                pepsiStudentList.add(pepsiStudent);
            }
            pepsiStudentService.saveBatch(pepsiStudentList);
        }
    }

    @Override
    public JsonResult updateIssue(PepsiIssuesVO pepsiIssuesVO) {
        // 1. 基础参数校验
        if (pepsiIssuesVO == null) {
            throw new ParameterException("参数不能为空");
        }
        if(pepsiIssuesVO.getValid() != null){
            throw new ParameterException("valid字段要在专用的url中修改");
        }


        if (pepsiIssuesVO.getId() == null) {
            throw new ParameterException("id不能为空");
        }

        PepsiIssues pepsiIssues = new PepsiIssues();
        BeanUtil.copyProperties(pepsiIssuesVO, pepsiIssues);

        // 2. 数据库更新
        boolean isSuccess = this.updateById(pepsiIssues);

        // 3. 返回结果
        if (isSuccess) {
            return JsonResult.ok("更新成功");
        } else {
            return JsonResult.error("更新失败，请稍后重试");
        }
    }

    //先根据id来检索issues是否存在，如果不存在，则抛出异常。如果存在，则修改issues的状态并更新
    @Override
    public JsonResult setValidIssue(Integer id) {
        // 1. 基础参数校验：id不能为空
        if (id == null) {
            throw new ParameterException("参数不能为空");
        }
        //2.根据ID查询事情是否存在
        PepsiIssues issues = this.getById(id);
        if (issues == null) {
            // 不存在则抛出异常（或直接返回失败）
            throw new ParameterException("该issue不存在，无法下线");
        }

        // 3. 检查是否已下线（避免重复操作）
        // 用valid字段标识：0=无效（已下线），1=有效（正常）
        //上线改下线，下线改上线
        if (issues.getValid() == PepsiConstants.PEPSI_NOT_VALID) {
            issues.setValid(PepsiConstants.PEPSI_VALID);
        }else {
            issues.setValid(PepsiConstants.PEPSI_NOT_VALID);
        }

        // 5. 保存更新到数据库
        boolean isSuccess = this.updateById(issues);

        // 6. 返回结果
        if (isSuccess) {
            updateProgressAfterValid(issues.getId(),issues.getValid());

            return JsonResult.ok("修改状态成功");
        } else {
            return JsonResult.error("修改状态失败，请稍后重试");
        }

    }

    @Override
    public PepsiIssues getParentIssues(Integer id, List<PepsiIssues> pepsiIssuesList) {
        for (PepsiIssues pepsiIssues : pepsiIssuesList) {
            if (pepsiIssues.getId().equals(id)) {
                return pepsiIssues;
            }
        }
        return null;
    }

    @Async
    protected Future<String> updateProgressAfterValid(Integer pepsiId, Integer valid){
        QueryWrapper<PepsiStudent> queryWrapperPepsiStudent = new QueryWrapper<PepsiStudent>()
                .eq("pepsi_id", pepsiId)
                .eq("finish_state",PepsiConstants.PEPSI_FINISHED);
        List<PepsiStudent> pepsiStudents = pepsiStudentMapper.selectList(queryWrapperPepsiStudent);
        List<Integer> studentIds = pepsiStudents.stream().map(PepsiStudent::getStudentId).collect(Collectors.toList());

        if(CollectionUtil.isEmpty(studentIds)){
            return new AsyncResult<>("没有需要更新的学生");
        }
        QueryWrapper<PepsiStudentProgress> queryWrapper = new QueryWrapper<PepsiStudentProgress>()
                .in("student_id",studentIds);
        List<PepsiStudentProgress> progresses = pepsiStudentProgressMapper.selectList(queryWrapper);

        for (PepsiStudentProgress progress : progresses) {
            if(valid == PepsiConstants.PEPSI_VALID){
                progress.setFinishCnt(progress.getFinishCnt()+1);
            }else{
                progress.setFinishCnt(progress.getFinishCnt()-1);
            }
            progress.setUpdateTime(null);
            progress.setCreateTime(null);
            pepsiStudentProgressMapper.updateById(progress);
        }
        return new AsyncResult<>("更新进度成功");


    }


//1.pepsiIssues的上线、下线、增加。
//2.可能会影响到Pepsistudent，新增一条pepsiIssues时，pepsistudent里面的数据也会进行相应的增加。√√√√√√√√√√√√√
//3.上线了数据之后，无法显示已经下线的数据，现有的后端的返回逻辑需要进行相应修改
//4.上/下线时可能会影响pepsiorogress，相关的完成进度。对此也需要进行相应修改
}