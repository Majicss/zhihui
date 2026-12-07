package com.egao.common.module.company.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.company.entity.PreachCloud;
import com.egao.common.module.company.entity.vo.PreachCloudExcelVO;
import com.egao.common.module.company.entity.vo.PreachCloudListVO;
import com.egao.common.module.company.entity.vo.PreachCloudListVO;
import com.egao.common.module.company.entity.vo.PreachExcelVO;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

/**
 * 空中宣讲会(PreachCloud)表数据库访问层
 *
 * @author dl
 * @since 2021-03-01 10:28:55
 */
@Repository
public interface PreachCloudMapper extends BaseMapper<PreachCloud> {

    /**
     * 查询空中宣讲会信息
     * @author
     * @param page 单位分页
     * @return 空中宣讲会信息列表
     */
    List<PreachCloudListVO> listPage(@Param("page") PageParam<PreachCloudListVO> page);

    /**
     * 查询需要索引数据
     * @param start page
     * @param end limit
     * @return 空中宣讲会信息列表
     */
    List<PreachCloud> initIndex(@Param("start") Integer start, @Param("end") Integer end);

    /**
     * 统计总数
     * @author
     * @param page 单位分页
     * @return
     */
    Integer countTotal(@Param("page") PageParam<PreachCloudListVO> page);
    /**
     * 统计省份
     * @author
     * @param page 单位分页
     * @return
     */
    List<Map<String, Object>> countProvince(@Param("page") PageParam<PreachCloudListVO> page);
    /**
     * 统计单位性质
     * @author
     * @param page 单位分页
     * @return
     */
    List<Map<String, Object>> countNature(@Param("page") PageParam<PreachCloudListVO> page);
    /**
     * 统计单位行业
     * @author
     * @param page 单位分页
     * @return
     */
    List<Map<String, Object>> countIndustry(@Param("page") PageParam<PreachCloudListVO> page);
    /**
     * 统计单位规模
     * @author
     * @param page 单位分页
     * @return
     */
    List<Map<String, Object>> countScale(@Param("page") PageParam<PreachCloudListVO> page);
    /**
     * 根据编号集合查询未过期的信息
     * @author
     * @param map 编号集合
     * @return
     */
    List<PreachCloud> getPreachCloudByIds(@Param("map") Map<String, Object> map);

    /**
     * 查询导出数据源
     * @param page 查询条件参数
     * @return List<PreachCloudExcelVO>
     */
    List<PreachCloudExcelVO> listExcel(@Param("page") Map<String, Object> page);
}
