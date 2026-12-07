package com.egao.common.module.company.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.company.entity.Company;
import com.egao.common.module.company.entity.vo.CompanyExcelVo;
import com.egao.common.module.company.entity.vo.CompanyListVO;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

/**
 * 单位接口mapper
 * @author dl
 */
@Repository
public interface CompanyMapper extends BaseMapper<Company> {
    /** 
     * 查询单位
     * @author
     * @param page 单位分页
     * @return 单位列表
     */
    List<CompanyListVO> listPage(@Param("page") PageParam<CompanyListVO> page);
    /**
     * 修改单位状态
     * @author
     * @param deleted 状态
     * @return
     */
    Integer updateCompanyDeleted(@Param("deleted") Integer deleted, @Param("id") Integer id);
    /**
     * 统计总数
     * @author
     * @param page 单位分页
     * @return
     */
    Integer countTotal(@Param("page") PageParam<CompanyListVO> page);
    /**
     * 统计省份
     * @author
     * @param page 单位分页
     * @return
     */
    List<Map<String, Object>> countProvince(@Param("page") PageParam<CompanyListVO> page);
    /**
     * 统计单位性质
     * @author
     * @param page 单位分页
     * @return
     */
    List<Map<String, Object>> countNature(@Param("page") PageParam<CompanyListVO> page);
    /**
     * 统计单位行业
     * @author
     * @param page 单位分页
     * @return
     */
    List<Map<String, Object>> countIndustry(@Param("page") PageParam<CompanyListVO> page);
    /**
     * 统计单位规模
     * @author
     * @param page 单位分页
     * @return
     */
    List<Map<String, Object>> countScale(@Param("page") PageParam<CompanyListVO> page);
    /**
     * 查询单位信息
     * @author
     * @param map 查询条件
     * @return
     */
    List<Company> getCompanyIdByCondition(@Param("map") Map<String, Object> map);
    /**
     * 查询导出数据源
     * @param page 查询条件参数
     * @return List<PreachExcelVO>
     */
    List<CompanyExcelVo> listExcel(@Param("page") Map<String, Object> page);
}
