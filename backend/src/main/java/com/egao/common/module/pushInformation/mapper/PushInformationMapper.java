package com.egao.common.module.pushInformation.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.pushInformation.entity.PushInformation;
import com.egao.common.module.pushInformation.param.PushInformationParam;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author lym
 * @date 2024/8/23 10:27
 */
public interface PushInformationMapper extends BaseMapper<PushInformation> {

    /**
     * 分页查询
     * @param page 查询分页参数
     * @return List<Article>
     */
    List<PushInformation> listPage(@Param("page") PageParam<PushInformationParam> page);
}
