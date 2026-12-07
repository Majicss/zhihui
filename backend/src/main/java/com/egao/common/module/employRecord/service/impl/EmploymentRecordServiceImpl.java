package com.egao.common.module.employRecord.service.impl;


import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.egao.common.core.Constants;
import com.egao.common.core.exception.BusinessException;
import com.egao.common.core.exception.ParameterException;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.employRecord.entity.EmployRecordParam;
import com.egao.common.module.employRecord.entity.EmployRecordVO;
import com.egao.common.module.employRecord.entity.EmploymentRecord;
import com.egao.common.module.employRecord.mapper.EmploymentRecordMapper;
import com.egao.common.module.employRecord.service.IEmploymentRecordService;
import com.egao.common.module.student.entity.Student;
import com.egao.common.module.student.service.StudentService;
import com.egao.common.module.system.constants.UserConstants;
import com.egao.common.module.system.entity.College;
import com.egao.common.module.system.entity.Dict;
import com.egao.common.module.system.entity.Major;
import com.egao.common.module.system.entity.User;
import com.egao.common.module.system.mapper.DictMapper;
import com.egao.common.module.system.mapper.UserMapper;
import com.egao.common.module.system.service.CollegeService;
import com.egao.common.module.system.service.MajorService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;


/**
 * 学生就业台账表 服务实现类
 *
 * @author Athrun
 */
@Service
public class EmploymentRecordServiceImpl extends ServiceImpl<EmploymentRecordMapper, EmploymentRecord> implements IEmploymentRecordService {

    @Override
    public JsonResult exportSchool(EmployRecordParam param) {
        List<EmployRecordVO> vos = baseMapper.export(param);
        return JsonResult.ok().setData(vos);
    }

    @Override
    public JsonResult exportCollege(EmployRecordParam param) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User curUser = (User) authentication.getPrincipal();
        if (StrUtil.isBlank(curUser.getCollegeCode())) {
            throw new BusinessException(Constants.RESULT_ERROR_CODE, "没有找到您的学院信息，请联系就业中心");
        }
        param.setCollegeCode(curUser.getCollegeCode());
        if(!StrUtil.isBlank(curUser.getSecCollegeCode())){
            param.setSecCollegeCode(curUser.getSecCollegeCode());
        }
        String degree = UserConstants.DEGREE_SCOPE_ALL.equals(curUser.getDegreeScope()) ? null : curUser.getDegreeScope();
        param.setDegree(degree);
        if (UserConstants.STUDENT_SCOPE_PART.equals(curUser.getStudentScope())) {
            param.setCollegeUserId(curUser.getUserId());
        }
        return exportSchool(param);
    }

    @Override
    public PageResult<EmployRecordVO> listAdmin(PageParam<EmployRecordVO> page) {
        return new PageResult<>(baseMapper.listAdmin(page), page.getTotal());
    }

    @Override
    public PageResult<EmployRecordVO> listCollege(PageParam<EmployRecordVO> page) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User curUser = (User) authentication.getPrincipal();
        if (StrUtil.isBlank(curUser.getCollegeCode())) {
            throw new BusinessException(Constants.RESULT_ERROR_CODE, "没有找到您的学院信息，请联系就业中心");
        }
        page.put("collegeCode", curUser.getCollegeCode());
        if(!StrUtil.isBlank(curUser.getSecCollegeCode())){
            page.put("secCollegeCode", curUser.getSecCollegeCode());
        }

        String degree = UserConstants.DEGREE_SCOPE_ALL.equals(curUser.getDegreeScope()) ? null : curUser.getDegreeScope();
        page.put("degree", degree);
        if (UserConstants.STUDENT_SCOPE_PART.equals(curUser.getStudentScope())) {
            page.put("collegeUserId", curUser.getUserId());
        }
        return listAdmin(page);
    }

    @Override
    public PageResult<EmploymentRecord> list(PageParam<EmploymentRecord> page) {
        return new PageResult<>(this.page(page).getRecords(), page.getTotal());
    }

    @Override
    public JsonResult read() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User curUser = (User) authentication.getPrincipal();
        QueryWrapper<Student> stuWrapper = new QueryWrapper<Student>().eq("user_id", curUser.getUserId())
                .eq("deleted", 0);
        QueryWrapper<EmploymentRecord> empWrapper = new QueryWrapper<EmploymentRecord>()
                .eq("user_id", curUser.getUserId()).eq("deleted", 0);
        EmployRecordVO vo = baseMapper.readByUser(curUser.getUserId());
        if (vo == null) {
            return JsonResult.error("未找到您的就业台帐信息，请联系就业中心");
        }
        return JsonResult.ok().setData(vo);
    }

    @Override
    public JsonResult read(Integer id) {
        if (id == null) {
            throw new ParameterException("参数对象为空");
        }

        EmployRecordVO vo = baseMapper.readById(id);
        return JsonResult.ok().setData(vo);
    }

    @Override
    public JsonResult add(EmploymentRecord employmentRecord) {
        if (employmentRecord ==null){
            throw new ParameterException("参数对象为空");
        }

        baseMapper.insert(employmentRecord);
        return JsonResult.ok("添加成功");
    }

    @Override
    public JsonResult update(EmploymentRecord employmentRecord) {
        if (employmentRecord == null) {
            throw new ParameterException("参数对象为空");
        }

        if (employmentRecord.getId() == null) {
            throw new ParameterException("参数对象id为空");
        }

        if (employmentRecord.getEmployFlag() == null) {
            throw new ParameterException("就业状态未填写");
        }
        employmentRecord.setUserId(null);
        employmentRecord.setStudentId(null);
        employmentRecord.setCreateTime(null);
        employmentRecord.setUpdateTime(null);
        baseMapper.updateById(employmentRecord);
        return JsonResult.ok("修改成功");
    }

    @Override
    public JsonResult delete(Integer[] ids) {
        if (ids == null) {
            throw new ParameterException("参数对象为空");
        }

        if (ids != null || ids.length > 0) {
            baseMapper.deleteBatchIds(Arrays.asList(ids));
        }
        return JsonResult.ok("删除成功");
    }

}