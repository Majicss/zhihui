package com.egao.common.publicly.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.publicly.entity.LinkVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 首页链接mapper接口
 * @author pyx
 */
public interface PubliclyLinkMapper extends BaseMapper<LinkVO> {
    /**
     * 根据类型查询链接
     * @param type 类型
     * @return
     */
    List<LinkVO> listType(@Param("type") String type);
}
