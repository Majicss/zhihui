package com.egao.common.module.position.service.impl;

import com.egao.common.core.exception.ParameterException;
import com.egao.common.core.web.JsonResult;
import com.egao.common.module.position.entity.UrgentMajorsItem;
import com.egao.common.module.position.mapper.UrgentMajorsItemMapper;
import com.egao.common.module.position.service.IUrgentMajorsItemService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author ld
 * @since 2025-07-04
 */
@Service
public class UrgentMajorsItemServiceImpl extends ServiceImpl<UrgentMajorsItemMapper, UrgentMajorsItem> implements IUrgentMajorsItemService {
    @Override
    public JsonResult addItems(UrgentMajorsItem model) {
        if (model == null){
            throw new ParameterException("参数对象为空");
        }

        baseMapper.insert(model);
        return JsonResult.ok("添加成功");
    }

    @Override
    public JsonResult updateItems(UrgentMajorsItem model) {
        if (model == null){
            throw new ParameterException("参数对象为空");
        }

        if (model.getId() == null){
            throw new ParameterException("参数对象id为空");
        }

        baseMapper.updateById(model);
        return JsonResult.ok("修改成功");
    }

    @Override
    public JsonResult deleteItems(List<Integer> ids) {
        if (ids != null || ids.size() > 0){
            baseMapper.deleteBatchIds(ids);
        }
        return JsonResult.ok("删除成功");
    }

    @Override
    public JsonResult readItems(Integer id) {
        if (id == null){
            throw new ParameterException("参数对象为空");
        }

        UrgentMajorsItem urgentMajorsItem = baseMapper.selectById(id);
        return JsonResult.ok().setData(urgentMajorsItem);
    }
}
