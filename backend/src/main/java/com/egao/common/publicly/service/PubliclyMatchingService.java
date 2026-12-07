package com.egao.common.publicly.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.company.entity.Position;
import com.egao.common.module.push.entity.PushMsg;
import com.egao.common.publicly.entity.PubliclyCareerVO;

import java.util.List;

/**
 * 信息推送接口
 * @author pyx
 */
public interface PubliclyMatchingService extends IService<PushMsg> {
    /**
     * 获取分页列表信息
     * @param page 分页参数
     * @return
     */
    List<PubliclyCareerVO> listPage(PageParam<PubliclyCareerVO> page);

    /**
     * 根据推送信息获取匹配职位和匹配度信息
     * @param pushMsg 推送信息
     * @return
     */
    List<Position> listPositionMating(PushMsg pushMsg);

    /**
     * 根据id获取推送信息详情
     * @param id
     * @return
     */
    JsonResult getId(Integer id);
}
