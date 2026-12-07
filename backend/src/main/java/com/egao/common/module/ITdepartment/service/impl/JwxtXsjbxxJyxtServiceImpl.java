package com.egao.common.module.ITdepartment.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.egao.common.core.exception.BusinessException;
import com.egao.common.core.web.JsonResult;
import com.egao.common.module.ITdepartment.entity.JwxtXsjbxxJyxt;
import com.egao.common.module.ITdepartment.mapper.JwxtXsjbxxJyxtMapper;
import com.egao.common.module.ITdepartment.service.IJwxtXsjbxxJyxtService;
import com.egao.common.module.ITdepartment.utils.ITDepartmentUtil;
import com.egao.common.module.student.constants.StudentConstants;
import com.egao.common.module.student.entity.Student;
import com.egao.common.module.student.entity.StudentRecord;
import com.egao.common.module.student.service.StudentRecordService;
import com.egao.common.module.student.service.StudentService;
import com.egao.common.module.system.entity.College;
import com.egao.common.module.system.entity.Major;
import com.egao.common.module.system.entity.User;
import com.egao.common.module.system.mapper.CollegeMapper;
import com.egao.common.module.system.mapper.MajorMapper;
import com.egao.common.module.system.service.CollegeService;
import com.egao.common.module.system.service.MajorService;
import com.egao.common.module.system.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * 学生基本信息表 Service 实现类
 */
@Service
public class JwxtXsjbxxJyxtServiceImpl extends ServiceImpl<JwxtXsjbxxJyxtMapper, JwxtXsjbxxJyxt> implements IJwxtXsjbxxJyxtService {

    @Autowired
    private StudentService studentService;

    @Autowired
    private MajorService majorService;

    @Autowired
    private CollegeService collegeService;

    @Autowired
    private MajorMapper majorMapper;

    @Autowired
    private CollegeMapper collegeMapper;

    @Autowired
    private StudentRecordService studentRecordService;

    @Autowired
    private UserService userService;


    @Override
    public JwxtXsjbxxJyxt getByXh(String xh) {
        QueryWrapper<JwxtXsjbxxJyxt> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("XH", xh);
        return this.getOne(queryWrapper);
    }

    @Override
    public String syncData(Integer yearId, User user) {
        Integer userId;
        if(user == null){
             user = userService.getByUsername("xgb9999");
             if(user !=  null){
                 userId = user.getUserId();
             }else{
                 throw new BusinessException("“信管部同步”尚未被创建，请创建该用户并赋予用户账号：“xgb9999”");
             }
        }else{
            userId = user.getUserId();
        }

        List<JwxtXsjbxxJyxt> bkss = null;
        if (yearId == null) {
            bkss = this.list();
        } else {
            bkss = this.list(new QueryWrapper<JwxtXsjbxxJyxt>().like("yjbynf", yearId));
        }

        List<Major> majors = majorService.list();
        List<College> colleges = collegeService.list();
        List<Student> students = studentService.list();

        Map<String, College> collegeMap = colleges.stream().collect(java.util.stream.Collectors.toMap(College::getName, college -> college));
        Map<String, Student> studentMap = students.stream().collect(java.util.stream.Collectors.toMap(Student::getXh, student -> student));

        int successCnt = 0;
        int failCnt = 0;
        int notChangeCnt = 0;

        Map<String,Integer> zymcAndXymcMap = new HashMap<>();

        for (JwxtXsjbxxJyxt bks : bkss) {
            Student oldstudent = studentMap.get(bks.getXh());
            if (oldstudent == null) {
                continue;
            }
            Student student = new Student();
            ITDepartmentUtil.matchMajorAndCollege(student, bks, majors, collegeMap);
            student.setBjhm(bks.getBjmc());
            student.setId(oldstudent.getId());
            student.setSyncTime(new Date());

            if (StrUtil.isBlank(student.getCollegeCode()) || StrUtil.isBlank(student.getMajorCode())) {
                log.warn("同步本科生失败：" + oldstudent.getXh() + ",学院："+bks.getXymc()+",专业："+bks.getZymc());
                student.setCollegeCode(null);
                student.setMajorCode(null);
                student.setSyncOk(StudentConstants.SYNC_FAIL);
                if(!StudentConstants.SYNC_FAIL.equals(student.getSyncOk())) {
                    if (studentService.updateById(student)) {
                        StudentRecord studentRecord = new StudentRecord(userId, student.getId(), StudentConstants.RECORD_TYPE_STUDENT, StudentConstants.RECORD_OPERATE_SYNC_FAIL, null);
                        studentRecordService.save(studentRecord);
                    }
                }
                failCnt++;
                String zymcAndXymc = bks.getXymc() + "-" + bks.getZymc();
                zymcAndXymcMap.put(zymcAndXymc, zymcAndXymcMap.getOrDefault(zymcAndXymc, 0) + 1);

            } else if (StrUtil.isNotBlank(oldstudent.getCollegeCode()) && StrUtil.isNotBlank(oldstudent.getMajorCode()) && StrUtil.isNotBlank(oldstudent.getBjhm())
                    && oldstudent.getCollegeCode().equals(student.getCollegeCode())
                    && oldstudent.getMajorCode().equals(student.getMajorCode())
                    && oldstudent.getBjhm().equals(student.getBjhm())) {
                notChangeCnt++;
                log.warn("学生信息未发生改变，跳过同步。");
            } else {
                if(StrUtil.isNotBlank(bks.getYjbynf())) {
                    student.setYearId(Integer.parseInt(bks.getYjbynf().substring(0, 4)));
                }
                student.setSyncOk(StudentConstants.SYNC_OK);
                if(studentService.updateById(student)){
                    String recordContent = ITDepartmentUtil.getStudentChangeStr(oldstudent, student);
                    StudentRecord studentRecord = new StudentRecord(userId, student.getId(), StudentConstants.RECORD_TYPE_STUDENT, StudentConstants.RECORD_OPERATE_SYNC_SUCCESS, recordContent);
                    studentRecordService.save(studentRecord);
                    successCnt++;
                }

            }
        }
        String yearStr = yearId == null ? "所有" : yearId+"年";
        return yearStr+"本科生已同步完毕。成功修改"+successCnt+"条数据，失败"+failCnt+"条数据，"+"未发生改变的"+notChangeCnt+"条数据。<br/>"+"未匹配的学院专业："+zymcAndXymcMap.toString();
    }

}