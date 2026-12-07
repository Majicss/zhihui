package com.egao.common.module.position.service;

import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.position.entity.CompanyAndPositions;
import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.module.position.entity.vo.CompanyAndPositionsListVo;
import com.egao.common.module.position.entity.vo.CompanyAndPositionsVo;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author ld
 * @since 2025-07-02
 */
public interface ICompanyAndPositionsService extends IService<CompanyAndPositions> {

    PageResult<CompanyAndPositionsListVo> allList(PageParam<CompanyAndPositions> page);

    PageResult<CompanyAndPositionsListVo> collegeList(PageParam<CompanyAndPositions> page);

    JsonResult read(Integer id);

    JsonResult getDict();

    JsonResult insert(CompanyAndPositionsVo model);

    JsonResult update(CompanyAndPositionsVo model);

    JsonResult delete(Integer[] ids);
}
