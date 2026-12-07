package com.egao.common.module.ITdepartment.utils;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.egao.common.module.ITdepartment.entity.JwxtXsjbxxJyxt;
import com.egao.common.module.ITdepartment.entity.YgbYjsjbxxJyxt;
import com.egao.common.module.student.entity.Student;
import com.egao.common.module.system.entity.College;
import com.egao.common.module.system.entity.Major;
import lombok.extern.slf4j.Slf4j;

import java.util.*;
import java.util.stream.Collectors;

@Slf4j
public class ITDepartmentUtil {
    public static Student matchMajorAndCollege(Student student, JwxtXsjbxxJyxt bks, List<Major> majors, Map<String, College> collegeMap){

        String collegeCode = getCollegeCode(bks, collegeMap);
        if(StrUtil.isBlank(collegeCode)){
            return student;
        }
        String majorCode = getMajorCode(bks.getZymc(), majors, collegeCode);

        student.setCollegeCode(collegeCode);
        student.setMajorCode(majorCode);
        return student;
    }

    public static Student matchMajorAndCollege(Student student, YgbYjsjbxxJyxt yjs, List<Major> majors, Map<String, College> collegeMap){

        String collegeCode = getCollegeCode(yjs, collegeMap);
        if(StrUtil.isBlank(collegeCode)){
            return student;
        }
        String majorCode = getMajorCode(yjs.getZymc(), majors, collegeCode);

        student.setCollegeCode(collegeCode);
        student.setMajorCode(majorCode);
        return student;
    }

    public static String getCollegeCode(JwxtXsjbxxJyxt bks, Map<String, College> collegeMap){
        String xymc = bks.getXymc();
        if(StrUtil.isNotBlank(xymc) && xymc.equals("纪检监察学院（国家治理学院）")){
            xymc = "纪检监察学院";
        }
        if(collegeMap.get(xymc) == null){
            log.error("未找到学院："+xymc);
            return null;
        }

        return collegeMap.get(xymc).getCode();
    }

    public static String getCollegeCode(YgbYjsjbxxJyxt yjs, Map<String, College> colleges){
        String yxmc = yjs.getYxmc();
        if(StrUtil.isNotBlank(yxmc) && yxmc.equals("纪检监察学院（国家治理学院）")){
            yxmc = "纪检监察学院研";
        }else if(StrUtil.isNotBlank(yxmc) && yxmc.equals("马克思主义学院")){
            yxmc = "马克思主义学院";
        }else if(StrUtil.isNotBlank(yxmc) && yxmc.equals("法律硕士教育中心")){
            yxmc = "法硕中心";
        }else if(StrUtil.isNotBlank(yxmc)){
            yxmc = yxmc+"研";
        }else{
            return null;
        }

        if(colleges.get(yxmc) == null){
            log.error("未找到学院："+yxmc);
            return null;
        }

        return colleges.get(yxmc).getCode();
    }

    public static String getMajorCode(String zymc, List<Major> majors, String collegeCode){
        List<Major> majorsMatch = majors.stream().filter(major -> major.getCollegeCode().equals(collegeCode)).collect(Collectors.toList());
        if(CollectionUtil.isEmpty(majorsMatch)){
            return null;
        }
        List<Major> majorsMatch2 = majorsMatch.stream().filter(major -> zymc.contains(major.getName())).collect(Collectors.toList());
        if(CollectionUtil.isEmpty(majorsMatch2)){
            return null;
        }
        List<String> majorNames = majorsMatch2.stream().map(Major::getName).collect(Collectors.toList());
        Set<String> majorNameSet = new HashSet<>(majorNames);
        if(CollectionUtil.isNotEmpty(majorNameSet) && majorNameSet.size() > 1){
            log.info("匹配的majorNames："+majorNameSet.toString()+",zymc:"+zymc);
        }
        String longestMajorName = majorNames.stream().max(String::compareTo).orElse("");
        List<Major> majorsMatch3 = majorsMatch2.stream().filter(major -> major.getName().equals(longestMajorName)).collect(Collectors.toList());
        Major recentCreateMajor = majorsMatch3.stream().max((major1, major2) -> major1.getCreateTime().compareTo(major2.getCreateTime())).orElse(null);
        if (recentCreateMajor != null) {
            return recentCreateMajor.getCode();
        }else {
            return null;
        }
    }


    public static String getStudentChangeStr(Student oldStudent, Student newStudent){
        Map<String, String> studentChangeMap = new HashMap<>();
        if(StrUtil.isNotBlank(oldStudent.getCollegeCode()) && StrUtil.isNotBlank(newStudent.getCollegeCode())
                && !oldStudent.getCollegeCode().equals(newStudent.getCollegeCode())){
            studentChangeMap.put("学院代码",oldStudent.getCollegeCode()+"->"+newStudent.getCollegeCode());
        }

        if(StrUtil.isNotBlank(oldStudent.getMajorCode()) && StrUtil.isNotBlank(newStudent.getMajorCode())
                && !oldStudent.getMajorCode().equals(newStudent.getMajorCode())){
            studentChangeMap.put("专业代码",oldStudent.getMajorCode()+"->"+newStudent.getMajorCode());
        }

        if(StrUtil.isNotBlank(oldStudent.getBjhm()) && StrUtil.isNotBlank(newStudent.getBjhm())
                && !oldStudent.getBjhm().equals(newStudent.getBjhm())){
            studentChangeMap.put("班级",oldStudent.getBjhm()+"->"+newStudent.getBjhm());
        }

        if(oldStudent.getYearId() != null && newStudent.getYearId() != null
                && !oldStudent.getYearId().equals(newStudent.getYearId())){
            studentChangeMap.put("入学年份",oldStudent.getYearId()+"->"+newStudent.getYearId());
        }
        return studentChangeMap.toString();
    }


}
