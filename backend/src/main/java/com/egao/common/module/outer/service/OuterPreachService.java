package com.egao.common.module.outer.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.outer.entity.OuterPreach;

import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Map;

/**
 * 校外宣讲会接口
 * @author pyx
 */
public interface OuterPreachService extends IService<OuterPreach> {
    /**
     * 分页查询校外宣讲会信息
     * @param pageParam 分页对象
     * @return
     */
    List<OuterPreach> listPage(PageParam<OuterPreach> pageParam);

    /**
     * 添加校外宣讲会信息
     * @param outerPreach 校外宣讲会信息
     * @return
     */
    JsonResult insertOuterPreach(OuterPreach outerPreach);

    /**
     * 修改校外宣讲会信息
     * @param outerPreach 校外宣讲会信息
     * @return
     */
    JsonResult updateOuterPreach(OuterPreach outerPreach);

    /**
     * 根据id删除校外宣讲会信息
     * @param id 信息id
     * @return
     */
    JsonResult deleteOuterPreach(Integer id);

    /**
     * 根据id查询单个校外宣讲会信息
     * @param id 信息id
     * @return
     */
    JsonResult getId(Integer id);

    /**
     * 查询所有校外宣讲会
     * @return
     */
    List<OuterPreach> listPreach();

    /**
     * 导出excel
     * @param page 请求参数（不含分页参数）
     * @param response response 响应下载excel
     */
    void exportExcel(Map<String, Object> page, HttpServletResponse response);
}
