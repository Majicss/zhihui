package com.egao.common.module.careerCounsel.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.careerCounsel.entity.CounselRecord;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.careerCounsel.entity.vo.CounselRecordVo;
import com.egao.common.module.careerCounsel.entity.vo.ReserveParam;
import com.egao.common.module.careerCounsel.entity.vo.UpdateParam;
import com.egao.common.module.recommendation.entity.vo.RecommendationAuditParam;


/**
 *  服务接口
 * @author ly
 */
public interface ICounselRecordService extends IService<CounselRecord> {

    //学生端
    /**
     * 预约
     * @param params 预约信息
     * @return JsonResult
     */
    JsonResult add(ReserveParam params);

    /**
     * 查询列表
     * @param page
     * @return PageResult<CounselRecord>
     */
    PageResult<CounselRecord> list(PageParam<CounselRecord> page);

    /**
     * 取消预约
     * @param id 信息
     * @return JsonResult
     */
    JsonResult cancelCounsel(Integer id);

    /**
     *修改预约信息
     * @param params 信息
     * @return JsonResult
     */
    JsonResult updateCounsel(UpdateParam params);


    //老师端
    /**
     * 预约记录列表
     * @param page
     * @return PageResult<CounselRecord>
     */
    PageResult<CounselRecordVo> listPage(PageParam<CounselRecord> page);

    /**
     * 根据id查询单个信息
     * @param id id
     * @return JsonResult
     */
    JsonResult read(Integer id);

    /**
     * 根据ids删除
     * @param ids ids
     * @return JsonResult
     */
    JsonResult delete(Integer[] ids);

    /**
     * 审核
     * @param param
     * @return
     */
    JsonResult audit(RecommendationAuditParam param);

    /**
     * 签到
     * @param model 信息
     * @return JsonResult
     */
    JsonResult sign(CounselRecord model);

    /**
     * 完成咨询
     * @param model 信息
     * @return JsonResult
     */
    JsonResult finish(CounselRecord model);
}