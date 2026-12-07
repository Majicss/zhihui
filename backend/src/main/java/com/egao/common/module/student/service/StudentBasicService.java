package com.egao.common.module.student.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.company.entity.vo.CompanyListVO;
import com.egao.common.module.cooperative.entity.CooperativeProjectActivityStudent;
import com.egao.common.module.student.entity.RegionDict;
import com.egao.common.module.student.entity.Student;
import com.egao.common.module.student.entity.StudentBasic;
import com.egao.common.module.student.entity.StudentSign;
import com.egao.common.module.student.entity.vo.StudentSignListVO;

import java.util.List;

/**
 * 学校基层接口Mapper
 * @author lsh
 */
public interface StudentBasicService extends IService<StudentBasic> {
    /**
     * 学校基层列表
     * @param page
     * @return
     */
    List<StudentBasic> listPage(PageParam<StudentBasic> page);

    /**
     * 学生基层列表
     * @param student
     * @return
     */
    StudentBasic BasicDetails(Student student);

    /**
     * 校基层详情
     * @param id
     * @return
     */
    StudentBasic BasicDetailSchool(Integer id);

    // 新增地区查询方法
    List<RegionDict> GetProvinces();
    List<RegionDict> GetCitiesByProvince(Integer provinceId);

    boolean validateCityBelonging(Integer provinceId, Integer cityId);
}
