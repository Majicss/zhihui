package com.egao.common.module.cms.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.cms.entity.SelectedColumn;
import com.egao.common.module.cms.entity.vo.SelectedColumnListVO;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


/**
 * (SelectedColumn)表数据库访问层
 *
 * @author makejava
 * @since 2021-04-26 13:50:33
 */
@Repository
public interface SelectedColumnMapper extends BaseMapper<SelectedColumn> {

    /**
     * 分页查询常见问题
     * @param page 分页参数
     * @return
     */
    List<SelectedColumnListVO> listPage(@Param("page") PageParam<SelectedColumnListVO> page);
}

