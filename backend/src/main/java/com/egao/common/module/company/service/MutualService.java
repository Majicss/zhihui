package com.egao.common.module.company.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.company.entity.Mutual;
import com.egao.common.module.company.entity.vo.*;

import java.util.List;

/**
 * 双选会(Mutual)表服务接口
 *
 * @author dl
 * @since 2021-02-24 13:52:35
 */
public interface MutualService extends IService<Mutual> {
    /**
     * 双选会列表查询
     * @param pageParam 分页对象
     * @return PositionListVO 双选会列表VO
     */
    List<MutualListVO> listPage(PageParam<MutualListVO> pageParam);
    /**
     * 添加双选会信息
     * @param mutualFormVO 双选会表单
     * @return JsonResult 结果对象
     */
    JsonResult saveMutual(MutualFormVO mutualFormVO);
    /**
     * 审核双选会信息
     * @param mutualApplyFormVO 双选会报名信息
     * @return JsonResult 结果对象
     */
    JsonResult checkMutual(MutualApplyFormVO mutualApplyFormVO);
    /**
     * 删除双选会信息
     * @param mutualFormVO 双选会报名信息
     * @return JsonResult 结果对象
     */
    JsonResult deleteMutual(MutualFormVO mutualFormVO);
    /**
     * 获取双选会信息
     * @param id 双选会编号
     * @return JsonResult 结果对象
     */
    JsonResult detail(Integer id);

    /**
     * 修改双选会信息
     * @param mutualFormVO 双选会表单
     * @return JsonResult 结果对象
     */
    JsonResult updateMutual(MutualFormVO mutualFormVO);
    /**
     * 查询报名信息列表
     * @param pageParam 双选会编号
     * @return JsonResult 结果对象
     */
    List<MutualApplyListVO> queryApply(PageParam<MutualListVO> pageParam);
    /**
     * 查询取消报名信息列表
     * @param pageParam 双选会编号
     * @return JsonResult 结果对象
     */
    JsonResult queryCancelApply(PageParam<MutualListVO> pageParam);


    /**
     * 根据公司ID、公司名称和标题查询相互的记录
     * 如果companyId不为空，则根据companyId，以及title查询，取交集；如果companyId为空，则根companyName，以及title查询，取并集
     * @param companyId 公司ID，用于指定查询的公司,可选
     * @param companyName 公司名称，作为查询的条件之一，可选
     * @param title 标题，用于匹配和查询相关记录，可选
     * @param mutualId 双选会Id，可选
     * @return 返回一个包含查询结果的JsonResult对象
     */
    JsonResult queryMutualFromCompanyTitle(Integer companyId, String companyName, String title,Integer mutualId);
}