package com.egao.common.module.position.service;

import com.egao.common.core.web.JsonResult;
import com.egao.common.module.position.entity.UrgentMajorsItem;
import com.baomidou.mybatisplus.extension.service.IService;
import io.swagger.models.auth.In;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author ld
 * @since 2025-07-04
 */
public interface IUrgentMajorsItemService extends IService<UrgentMajorsItem> {

    JsonResult addItems(UrgentMajorsItem model);

    JsonResult updateItems(UrgentMajorsItem model);

    JsonResult deleteItems(List<Integer> ids);

    JsonResult readItems(Integer id);
}
