package com.egao.common.publicly.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.company.entity.Company;
import com.egao.common.module.student.entity.vo.StudentSignAdminListVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 单位mapper接口
 * @author pyx
 */
public interface PubliclyCompanyMapper extends BaseMapper<Company> {
    /**
     * 根据id查询单位详情
     * @param id 单位id
     * @return
     */
    Company getId(Integer id);

    /**
     * 分页查询企业招聘情况
     * @param page PageParam<StudentSign>
     * @return List<StudentSignAdminListVO>
     */
    List<StudentSignAdminListVO> listPage(
            @Param("page") PageParam<StudentSignAdminListVO> page,
            @Param("companyId") Long companyId
    );

}
