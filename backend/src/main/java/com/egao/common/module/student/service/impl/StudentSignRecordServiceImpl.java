package com.egao.common.module.student.service.impl;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.druid.sql.visitor.functions.If;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.egao.common.core.exception.BusinessException;
import com.egao.common.core.web.JsonResult;
import com.egao.common.module.student.constants.StudentConstants;
import com.egao.common.module.student.entity.Student;
import com.egao.common.module.student.entity.StudentRecord;
import com.egao.common.module.student.entity.StudentSignRecord;
import com.egao.common.module.student.entity.vo.StudentSignStatisticsCollegeVO;
import com.egao.common.module.student.mapper.StudentSignRecordMapper;
import com.egao.common.module.student.service.StudentService;
import com.egao.common.module.student.service.StudentSignRecordService;
import com.egao.common.module.student.service.StudentSignService;
import com.egao.common.module.system.entity.Year;
import com.egao.common.module.system.service.YearService;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 * 学生就业记录Service实现
 *
 * @author 陈龙
 * @since 2024年04月08日 10:12:57
 */
@Service
public class StudentSignRecordServiceImpl extends ServiceImpl<StudentSignRecordMapper, StudentSignRecord>
        implements StudentSignRecordService {

    @Autowired
    private StudentService studentService;
    @Autowired
    private StudentSignService studentSignService;
    @Autowired
    private YearService yearService;


    @Override
    public void recordStudentSignRate(Integer year, String xl, String date1, String date2) {
        /*学生的就业情况与学院就业率 student*/
        List<StudentSignStatisticsCollegeVO> studentList = studentService.collegeStudentCount(year, xl, null);
        if (studentList.isEmpty()) {
            return;
        }

        /*这个是最后返回的数据，查的是student_sign*/
        List<StudentSignStatisticsCollegeVO> studentSignList = studentSignService.collegeStudentSignCount(year, xl, null, date1, date2);
        if (studentSignList.isEmpty()) {
            return;
        }

        // 结果集装载学院名称、学院人数
        // 结果集加入统计为0的学院
        for (StudentSignStatisticsCollegeVO student : studentList) {
            boolean b = false;
            for (StudentSignStatisticsCollegeVO sign : studentSignList) {
                if (student.getCollegeCode().equals(sign.getCollegeCode())) {
                    sign.setCollegeName(student.getCollegeName());
                    sign.setCollegeRate5(student.getCollegeRate5());
                    sign.setCollegeRate8(student.getCollegeRate8());
                    sign.setStudentCount(student.getStudentCount());
                    b = true;
                }
            }
            if (!b) {
                studentSignList.add(new StudentSignStatisticsCollegeVO(student.getCollegeName(), student.getCollegeCode(), student.getStudentCount()));
            }
        }

        // 定向生算进签约率
        List<Student> dxList = studentService.list(new QueryWrapper<Student>()
                .select("COUNT(1) id, college_code")
                .eq("year_id", year)
                .eq("pyfs", StudentConstants.PYFS_DX)
                .and("1".equals(xl), d -> d.eq("xl", "31").or().eq("xl", "25"))
                .eq("2".equals(xl), "xl", "11")
                .eq("3".equals(xl), "xl", "01")
                .and("4".equals(xl), d -> d.eq("xl", "11").or().eq("xl", "01"))
                .groupBy("college_code")
        );
        for (StudentSignStatisticsCollegeVO sign : studentSignList) {
            for (Student student : dxList) {
                if (sign.getCollegeCode().equals(student.getCollegeCode())) {
                    sign.setStudentSignCount(sign.getStudentSignCount() + student.getId());
                    sign.setXyjyCount(sign.getXyjyCount() + student.getId());
                }
            }
        }

        // 合计参数
        String totalName = "合计";
        Integer totalStudent = 0;
        Integer totalStudentSign = 0;
        Integer totalXyjy = 0;
        Integer totalZzcy = 0;
        Integer totalLhjy = 0;
        Integer totalZyzy = 0;
        Integer totalSx = 0;
        Integer totalCgcj = 0;
        Integer totalDjy = 0;

        // 开始计算百分比
        String rate = "#.##%";
        for (StudentSignStatisticsCollegeVO item : studentSignList) {
            Integer studentCount = item.getStudentCount();
            Integer studentSignCount = item.getStudentSignCount();

            BigDecimal studentRateB = NumberUtil.div(studentSignCount, studentCount);
            String studentRate = NumberUtil.decimalFormat(rate, studentRateB);
            item.setStudentRate(studentRate);

            BigDecimal xyjyRateB = NumberUtil.div(item.getXyjyCount(), studentCount);
            String xyjyRate = NumberUtil.decimalFormat(rate, xyjyRateB);
            item.setXyjyRate(xyjyRate);

            BigDecimal zzcyRateB = NumberUtil.div(item.getZzcyCount(), studentCount);
            String zzcyRate = NumberUtil.decimalFormat(rate, zzcyRateB);
            item.setZzcyRate(zzcyRate);

            BigDecimal lhjyRateB = NumberUtil.div(item.getLhjyCount(), studentCount);
            String lhjyRate = NumberUtil.decimalFormat(rate, lhjyRateB);
            item.setLhjyRate(lhjyRate);

            BigDecimal zyzyRateB = NumberUtil.div(item.getZyzyCount(), studentCount);
            String zyzyRate = NumberUtil.decimalFormat(rate, zyzyRateB);
            item.setZyzyRate(zyzyRate);

            BigDecimal sxRateB = NumberUtil.div(item.getSxCount(), studentCount);
            String sxRate = NumberUtil.decimalFormat(rate, sxRateB);
            item.setSxRate(sxRate);

            BigDecimal cgcjRateB = NumberUtil.div(item.getCgcjCount(), studentCount);
            String cgcjRate = NumberUtil.decimalFormat(rate, cgcjRateB);
            item.setCgcjRate(cgcjRate);

            Integer djyCount = studentCount - studentSignCount;
            BigDecimal djyRateB = NumberUtil.div(djyCount, studentCount);
            String djyRate = NumberUtil.decimalFormat(rate, djyRateB);
            item.setDjyRate(djyRate);
            item.setDjyCount(djyCount);

            totalStudent += studentCount;
            totalStudentSign += studentSignCount;
            totalXyjy += item.getXyjyCount();
            totalZzcy += item.getZzcyCount();
            totalLhjy += item.getLhjyCount();
            totalZyzy += item.getZyzyCount();
            totalSx += item.getSxCount();
            totalCgcj += item.getCgcjCount();
            totalDjy += item.getDjyCount();
        }

        // 合计
        StudentSignStatisticsCollegeVO total = new StudentSignStatisticsCollegeVO();
        total.setCollegeCode("0");
        total.setCollegeName(totalName);
        total.setStudentCount(totalStudent);
        total.setStudentSignCount(totalStudentSign);

        BigDecimal studentRateB = NumberUtil.div(totalStudentSign, totalStudent);
        String studentRate = NumberUtil.decimalFormat(rate, studentRateB);
        total.setStudentRate(studentRate);

        BigDecimal xyjyRateB = NumberUtil.div(totalXyjy, totalStudent);
        String xyjyRate = NumberUtil.decimalFormat(rate, xyjyRateB);
        total.setXyjyRate(xyjyRate);
        total.setXyjyCount(totalXyjy);

        BigDecimal zzcyRateB = NumberUtil.div(totalZzcy, totalStudent);
        String zzcyRate = NumberUtil.decimalFormat(rate, zzcyRateB);
        total.setZzcyRate(zzcyRate);
        total.setZzcyCount(totalZzcy);

        BigDecimal lhjyRateB = NumberUtil.div(totalLhjy, totalStudent);
        String lhjyRate = NumberUtil.decimalFormat(rate, lhjyRateB);
        total.setLhjyRate(lhjyRate);
        total.setLhjyCount(totalLhjy);

        BigDecimal zyzyRateB = NumberUtil.div(totalZyzy, totalStudent);
        String zyzyRate = NumberUtil.decimalFormat(rate, zyzyRateB);
        total.setZyzyRate(zyzyRate);
        total.setZyzyCount(totalZyzy);

        BigDecimal sxRateB = NumberUtil.div(totalSx, totalStudent);
        String sxRate = NumberUtil.decimalFormat(rate, sxRateB);
        total.setSxRate(sxRate);
        total.setSxCount(totalSx);

        BigDecimal cgcjRateB = NumberUtil.div(totalCgcj, totalStudent);
        String cgcjRate = NumberUtil.decimalFormat(rate, cgcjRateB);
        total.setCgcjRate(cgcjRate);
        total.setCgcjCount(totalCgcj);

        BigDecimal djyRateB = NumberUtil.div(totalDjy, totalStudent);
        String djyRate = NumberUtil.decimalFormat(rate, djyRateB);
        total.setDjyRate(djyRate);
        total.setDjyCount(totalDjy);

        studentSignList.add(0, total);

        // 数据转换 studentSignList -> studentSignRecordList
        List<StudentSignRecord> studentSignRecordList =
                getStudentSignRecords(xl, studentSignList, year);

        // 判断当天是否有对应学历的数据，如果有就删除原有的数据
        Date createTime = new Date();
        DateTime beginOfDay = DateUtil.beginOfDay(createTime);
        DateTime endOfDay = DateUtil.endOfDay(createTime);
        StudentSignRecord one = this.baseMapper.selectOne(
                new LambdaQueryWrapper<>(StudentSignRecord.class)
                        .eq(StudentSignRecord::getYear, year)
                        .eq(StudentSignRecord::getXl, xl)
                        .between(StudentSignRecord::getCreateTime, beginOfDay, endOfDay)
                        .orderByDesc(StudentSignRecord::getCreateTime)
                        .last("limit 1"));
        if (!Objects.isNull(one)) {
            int delete = this.baseMapper.delete(
                    new LambdaQueryWrapper<>(StudentSignRecord.class)
                            .eq(StudentSignRecord::getYear, year)
                            .eq(StudentSignRecord::getXl, xl)
                            .between(StudentSignRecord::getCreateTime, beginOfDay, endOfDay));
            if (delete <= 0) {
                throw new RuntimeException("删除重复学院就业率记录失败");
            }
        }

        // 保存
        if (!this.saveBatch(studentSignRecordList)) {
            throw new RuntimeException("保存学院就业率记录失败");
        }
    }

    @Override
    public void recordStudentSignRateNoDelete(Integer year, String xl, Date createTime) {
        /*学生的就业情况与学院就业率 student*/
        List<StudentSignStatisticsCollegeVO> studentList = studentService.collegeStudentCount(year, xl, null);
        if (studentList.isEmpty()) {
            return;
        }

        String date2 = createTime + " 22:00:00";

        /*这个是最后返回的数据，查的是student_sign*/
        List<StudentSignStatisticsCollegeVO> studentSignList = studentSignService.collegeStudentSignCount(year, xl, null, null, date2);
        if (studentSignList.isEmpty()) {
            return;
        }

        // 结果集装载学院名称、学院人数
        // 结果集加入统计为0的学院
        for (StudentSignStatisticsCollegeVO student : studentList) {
            boolean b = false;
            for (StudentSignStatisticsCollegeVO sign : studentSignList) {
                if (student.getCollegeCode().equals(sign.getCollegeCode())) {
                    sign.setCollegeName(student.getCollegeName());
                    sign.setCollegeRate5(student.getCollegeRate5());
                    sign.setCollegeRate8(student.getCollegeRate8());
                    sign.setStudentCount(student.getStudentCount());
                    b = true;
                }
            }
            if (!b) {
                studentSignList.add(new StudentSignStatisticsCollegeVO(student.getCollegeName(), student.getCollegeCode(), student.getStudentCount()));
            }
        }

        // 定向生算进签约率
        List<Student> dxList = studentService.list(new QueryWrapper<Student>()
                .select("COUNT(1) id, college_code")
                .eq("year_id", year)
                .eq("pyfs", StudentConstants.PYFS_DX)
                .and("1".equals(xl), d -> d.eq("xl", "31").or().eq("xl", "25"))
                .eq("2".equals(xl), "xl", "11")
                .eq("3".equals(xl), "xl", "01")
                .and("4".equals(xl), d -> d.eq("xl", "11").or().eq("xl", "01"))
                .groupBy("college_code")
        );
        for (StudentSignStatisticsCollegeVO sign : studentSignList) {
            for (Student student : dxList) {
                if (sign.getCollegeCode().equals(student.getCollegeCode())) {
                    sign.setStudentSignCount(sign.getStudentSignCount() + student.getId());
                    sign.setXyjyCount(sign.getXyjyCount() + student.getId());
                }
            }
        }

        // 合计参数
        String totalName = "合计";
        Integer totalStudent = 0;
        Integer totalStudentSign = 0;
        Integer totalXyjy = 0;
        Integer totalZzcy = 0;
        Integer totalLhjy = 0;
        Integer totalZyzy = 0;
        Integer totalSx = 0;
        Integer totalCgcj = 0;
        Integer totalDjy = 0;

        // 开始计算百分比
        String rate = "#.##%";
        for (StudentSignStatisticsCollegeVO item : studentSignList) {
            Integer studentCount = item.getStudentCount();
            Integer studentSignCount = item.getStudentSignCount();

            BigDecimal studentRateB = NumberUtil.div(studentSignCount, studentCount);
            String studentRate = NumberUtil.decimalFormat(rate, studentRateB);
            item.setStudentRate(studentRate);

            BigDecimal xyjyRateB = NumberUtil.div(item.getXyjyCount(), studentCount);
            String xyjyRate = NumberUtil.decimalFormat(rate, xyjyRateB);
            item.setXyjyRate(xyjyRate);

            BigDecimal zzcyRateB = NumberUtil.div(item.getZzcyCount(), studentCount);
            String zzcyRate = NumberUtil.decimalFormat(rate, zzcyRateB);
            item.setZzcyRate(zzcyRate);

            BigDecimal lhjyRateB = NumberUtil.div(item.getLhjyCount(), studentCount);
            String lhjyRate = NumberUtil.decimalFormat(rate, lhjyRateB);
            item.setLhjyRate(lhjyRate);

            BigDecimal zyzyRateB = NumberUtil.div(item.getZyzyCount(), studentCount);
            String zyzyRate = NumberUtil.decimalFormat(rate, zyzyRateB);
            item.setZyzyRate(zyzyRate);

            BigDecimal sxRateB = NumberUtil.div(item.getSxCount(), studentCount);
            String sxRate = NumberUtil.decimalFormat(rate, sxRateB);
            item.setSxRate(sxRate);

            BigDecimal cgcjRateB = NumberUtil.div(item.getCgcjCount(), studentCount);
            String cgcjRate = NumberUtil.decimalFormat(rate, cgcjRateB);
            item.setCgcjRate(cgcjRate);

            Integer djyCount = studentCount - studentSignCount;
            BigDecimal djyRateB = NumberUtil.div(djyCount, studentCount);
            String djyRate = NumberUtil.decimalFormat(rate, djyRateB);
            item.setDjyRate(djyRate);
            item.setDjyCount(djyCount);

            totalStudent += studentCount;
            totalStudentSign += studentSignCount;
            totalXyjy += item.getXyjyCount();
            totalZzcy += item.getZzcyCount();
            totalLhjy += item.getLhjyCount();
            totalZyzy += item.getZyzyCount();
            totalSx += item.getSxCount();
            totalCgcj += item.getCgcjCount();
            totalDjy += item.getDjyCount();
        }

        // 合计
        StudentSignStatisticsCollegeVO total = new StudentSignStatisticsCollegeVO();
        total.setCollegeCode("0");
        total.setCollegeName(totalName);
        total.setStudentCount(totalStudent);
        total.setStudentSignCount(totalStudentSign);

        BigDecimal studentRateB = NumberUtil.div(totalStudentSign, totalStudent);
        String studentRate = NumberUtil.decimalFormat(rate, studentRateB);
        total.setStudentRate(studentRate);

        BigDecimal xyjyRateB = NumberUtil.div(totalXyjy, totalStudent);
        String xyjyRate = NumberUtil.decimalFormat(rate, xyjyRateB);
        total.setXyjyRate(xyjyRate);
        total.setXyjyCount(totalXyjy);

        BigDecimal zzcyRateB = NumberUtil.div(totalZzcy, totalStudent);
        String zzcyRate = NumberUtil.decimalFormat(rate, zzcyRateB);
        total.setZzcyRate(zzcyRate);
        total.setZzcyCount(totalZzcy);

        BigDecimal lhjyRateB = NumberUtil.div(totalLhjy, totalStudent);
        String lhjyRate = NumberUtil.decimalFormat(rate, lhjyRateB);
        total.setLhjyRate(lhjyRate);
        total.setLhjyCount(totalLhjy);

        BigDecimal zyzyRateB = NumberUtil.div(totalZyzy, totalStudent);
        String zyzyRate = NumberUtil.decimalFormat(rate, zyzyRateB);
        total.setZyzyRate(zyzyRate);
        total.setZyzyCount(totalZyzy);

        BigDecimal sxRateB = NumberUtil.div(totalSx, totalStudent);
        String sxRate = NumberUtil.decimalFormat(rate, sxRateB);
        total.setSxRate(sxRate);
        total.setSxCount(totalSx);

        BigDecimal cgcjRateB = NumberUtil.div(totalCgcj, totalStudent);
        String cgcjRate = NumberUtil.decimalFormat(rate, cgcjRateB);
        total.setCgcjRate(cgcjRate);
        total.setCgcjCount(totalCgcj);

        BigDecimal djyRateB = NumberUtil.div(totalDjy, totalStudent);
        String djyRate = NumberUtil.decimalFormat(rate, djyRateB);
        total.setDjyRate(djyRate);
        total.setDjyCount(totalDjy);

        studentSignList.add(0,total);

        // 数据转换 studentSignList -> studentSignRecordList
        List<StudentSignRecord> studentSignRecordList =
                getStudentSignRecords(xl, studentSignList, year);

        for (StudentSignRecord studentSignRecord : studentSignRecordList) {
            LocalDate localDate = createTime.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            LocalDateTime localDateTime = localDate.atTime(18, 0);
            Date newCreateTime = Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());
            studentSignRecord.setCreateTime(newCreateTime);
            studentSignRecord.setUpdateTime(newCreateTime);
        }

        // 判断当天是否有对应学历的数据，如果有就删除原有的数据
        DateTime beginOfDay = DateUtil.beginOfDay(createTime);
        DateTime endOfDay = DateUtil.endOfDay(createTime);
        StudentSignRecord one = this.baseMapper.selectOne(
                new LambdaQueryWrapper<>(StudentSignRecord.class)
                        .eq(StudentSignRecord::getYear, year)
                        .eq(StudentSignRecord::getXl, xl)
                        .between(StudentSignRecord::getCreateTime, beginOfDay, endOfDay)
                        .orderByDesc(StudentSignRecord::getCreateTime)
                        .last("limit 1"));
        if (!Objects.isNull(one)) {
            int delete = this.baseMapper.delete(
                    new LambdaQueryWrapper<>(StudentSignRecord.class)
                            .eq(StudentSignRecord::getYear, year)
                            .eq(StudentSignRecord::getXl, xl)
                            .between(StudentSignRecord::getCreateTime, beginOfDay, endOfDay));
            if (delete <= 0) {
                throw new RuntimeException("删除重复学院就业率记录失败");
            }
        }

        // 保存
        if (!this.saveBatch(studentSignRecordList)) {
            throw new RuntimeException("保存学院就业率记录失败");
        }
    }

    @Override
    public List<StudentSignRecord> getStudentSignRateRecord(Integer year, String xl, Date createTime) {
        // 如果输入时间为空，就获取最近一组数据
        if (Objects.isNull(createTime)) {
            // 最近一条的时间
            StudentSignRecord studentSignRecord = this.baseMapper.selectOne(
                    new LambdaQueryWrapper<>(StudentSignRecord.class)
                            .orderByDesc(StudentSignRecord::getCreateTime)
                            .last("limit 1"));
            if (Objects.isNull(studentSignRecord)) {
                throw new BusinessException("暂无数据");
            }
            createTime = studentSignRecord.getCreateTime();
        }

        // 查询这一天内的数据
        DateTime beginOfDay = DateUtil.beginOfDay(createTime);
        DateTime dateTime = DateUtil.endOfDay(createTime);
        return this.baseMapper.selectList(
                new LambdaQueryWrapper<StudentSignRecord>()
                        .eq(StudentSignRecord::getYear, year)
                        .eq(!StrUtil.isBlank(xl), StudentSignRecord::getXl, xl)
                        .between(StudentSignRecord::getCreateTime, beginOfDay, dateTime)
                        .orderByAsc(StudentSignRecord::getSort)
        );
    }

    @Override
    public List<StudentSignRecord> getStudentSignRateRecord(Integer year, String xl, Date startTime, Date endTime) {

        return baseMapper.selectAllRateRecord(year, xl, startTime, endTime);
    }


    @NotNull
    private static List<StudentSignRecord> getStudentSignRecords(String xl, List<StudentSignStatisticsCollegeVO> studentSignList, Integer year) {
        List<StudentSignRecord> studentSignRecordList = new ArrayList<>();
        int sort = 0;
        for (StudentSignStatisticsCollegeVO collegeVO : studentSignList) {
            StudentSignRecord studentSignRecord = new StudentSignRecord();

            // 毕业学年
            studentSignRecord.setYear(year);
            // 标题（全部或学院名称）
            studentSignRecord.setTitle(collegeVO.getCollegeName());
            // 总学生人数
            studentSignRecord.setCount(collegeVO.getStudentCount());
            // 学历
            studentSignRecord.setXl(xl);
            // 总的就业率
            studentSignRecord.setTotalRate(collegeVO.getStudentRate());
            studentSignRecord.setTotalCount(collegeVO.getStudentSignCount());
            // 协议就业率
            studentSignRecord.setXyRate(collegeVO.getXyjyRate());
            studentSignRecord.setXyCount(collegeVO.getXyjyCount());
            // 灵活就业率
            studentSignRecord.setLhRate(collegeVO.getLhjyRate());
            studentSignRecord.setLhCount(collegeVO.getLhjyCount());
            // 升学率
            studentSignRecord.setSxRate(collegeVO.getSxRate());
            studentSignRecord.setSxCount(collegeVO.getSxCount());
            // 出国出境率
            studentSignRecord.setCgRate(collegeVO.getCgcjRate());
            studentSignRecord.setCgCount(collegeVO.getCgcjCount());
            // 自主创业率
            studentSignRecord.setZzRate(collegeVO.getZzcyRate());
            studentSignRecord.setZzCount(collegeVO.getZzcyCount());
            // 自由职业率
            studentSignRecord.setZyRate(collegeVO.getZyzyRate());
            studentSignRecord.setZyCount(collegeVO.getZyzyCount());
            // 待就业率
            studentSignRecord.setDaiRate(collegeVO.getDjyRate());
            studentSignRecord.setDaiCount(collegeVO.getDjyCount());
            // 排序
            studentSignRecord.setSort(sort++);

            studentSignRecordList.add(studentSignRecord);
        }
        return studentSignRecordList;
    }

}
