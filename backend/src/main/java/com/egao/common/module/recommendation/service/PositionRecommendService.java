package com.egao.common.module.recommendation.service;

import com.egao.common.module.recommendation.entity.StudentWillingness;
import com.egao.common.module.recommendation.entity.vo.PositionRecommendVO;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.core.web.JsonResult;

/**
 * 岗位推荐服务接口
 *
 * @author AI Assistant
 */
public interface PositionRecommendService {

    /**
     * 获取学生的就业意愿信息
     *
     * @param userId 登录用户ID
     * @return 学生就业意愿信息
     */
    StudentWillingness getStudentWillingness(Integer userId);

    /**
     * 为学生推荐岗位
     * 根据学生的就业意愿与企业岗位进行智能匹配
     *
     * @param userId 用户ID
     * @param pageParam 分页参数
     * @return 推荐结果分页
     */
    PageResult<PositionRecommendVO> recommendPositions(Integer userId, PageParam<PositionRecommendVO> pageParam);

    /**
     * 获取推荐岗位详情
     *
     * @param userId 用户ID
     * @param positionId 岗位ID
     * @return 推荐详情
     */
    PositionRecommendVO getRecommendDetail(Integer userId, Integer positionId);

    /**
     * 标记推荐岗位为已读
     *
     * @param userId 用户ID
     * @param positionId 岗位ID
     * @return 操作结果
     */
    boolean markAsRead(Integer userId, Integer positionId);

    /**
     * 投递简历到岗位所属单位邮箱
     *
     * @param userId 用户ID
     * @param positionId 岗位ID
     * @return 操作结果
     */
    JsonResult applyPosition(Integer userId, Integer positionId);

    /**
     * 获取学生推荐历史
     *
     * @param userId 用户ID
     * @param pageParam 分页参数
     * @return 推荐历史分页
     */
    PageResult<PositionRecommendVO> getRecommendHistory(Integer userId, PageParam<PositionRecommendVO> pageParam);

    /**
     * 批量生成推荐（定时任务调用）
     *
     * @param yearId 学年ID
     * @return 生成数量
     */
    int batchGenerateRecommend(Integer yearId);

    /**
     * 获取学生岗位推荐统计信息
     * 不带分页，直接返回总数、已读数、平均匹配度
     *
     * @param userId 用户ID
     * @return 统计结果数组 [总数, 已读数, 平均匹配度(%)]
     */
    int[] getRecommendStats(Integer userId);

    int[] getRecommendStats(StudentWillingness willingness);
}
