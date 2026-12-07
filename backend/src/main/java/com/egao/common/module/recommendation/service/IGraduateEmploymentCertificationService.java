package com.egao.common.module.recommendation.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.recommendation.entity.GraduateEmploymentCertification;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.recommendation.entity.vo.RecommendationAuditParam;
import com.egao.common.module.recommendation.entity.vo.RecommendationListVo;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;


/**
 *  服务接口
 * @author shu
 */
public interface IGraduateEmploymentCertificationService extends IService<GraduateEmploymentCertification> {

    /**
     * 查询列表
     * @param page
     * @return PageResult<GraduateEmploymentCertification>
     */
    PageResult<RecommendationListVo> list(PageParam<GraduateEmploymentCertification> page);

    /**
     * 根据id查询单个信息
     * @param id id
     * @return JsonResult
     */
    JsonResult read(Integer id);

    /**
     * 添加
     * @param model 信息
     * @return JsonResult
     */
    JsonResult add(GraduateEmploymentCertification model);

    /**
     * 修改信息
     * @param model 信息
     * @return JsonResult
     */
    JsonResult update(GraduateEmploymentCertification model);

    /**
     * 根据ids删除
     * @param ids ids
     * @return JsonResult
     */
    JsonResult delete(Integer[] ids);

    /**
     * 提交推荐表
     * @param id
     * @return
     */
    JsonResult submit(Integer id);

    /**
     * 审核
     * @param param
     * @return
     */
    JsonResult audit(RecommendationAuditParam param);

    /**
     * 导出
     * @param id
     * @param response
     */
    JsonResult export(Integer id, HttpServletResponse response) throws IOException;

    /**
     * 本人查询
     * @return
     */
    JsonResult read();

}