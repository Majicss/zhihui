package com.egao.common.module.world.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.world.entity.WorldGame;
import com.egao.common.module.world.vo.WorldGamePubliclyVO;
import com.egao.common.module.world.vo.WorldGameVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * WorldGame Mapper
 * @author root
 */
public interface WorldGameMapper extends BaseMapper<WorldGame> {

    /**
     * 查询列表
     * @param page
     * @return
     */
    List<WorldGame> listPage(@Param("page") PageParam<WorldGame> page);

    /**
     * 查询公开列表
     * @param page
     * @return
     */
    List<WorldGamePubliclyVO> listPubliclyPage(@Param("page") PageParam<WorldGamePubliclyVO> page);
}
