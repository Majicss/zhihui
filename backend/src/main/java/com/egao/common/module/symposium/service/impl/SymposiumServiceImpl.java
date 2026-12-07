package com.egao.common.module.symposium.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.egao.common.core.exception.ParameterException;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.symposium.entity.Symposium;
import com.egao.common.module.symposium.mapper.SymposiumMapper;
import com.egao.common.module.symposium.service.ISymposiumService;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;


/**
 * 座谈会记录表 服务实现类
 *
 * @author ly
 */
@Service
public class SymposiumServiceImpl extends ServiceImpl<SymposiumMapper, Symposium> implements ISymposiumService {

    @Override
    public PageResult<Symposium> list(PageParam<Symposium> page) {

        QueryWrapper<Symposium> wrapper = new QueryWrapper<>();

        wrapper.like(page.getPageData().get("topic") != null, "topic", page.getPageData().get("topic"));
        wrapper.ge(page.getPageData().get("beginDate") != null, "meeting_date", page.getPageData().get("beginDate"));
        wrapper.lt(page.getPageData().get("endDate") != null, "meeting_date", page.getPageData().get("endDate"));
        wrapper.like(page.getPageData().get("location") != null, "location", page.getPageData().get("location"));
        wrapper.like(page.getPageData().get("host") != null,"host",page.getPageData().get("host"));
        wrapper.like(page.getPageData().get("newsLink") != null,"news_link",page.getPageData().get("newsLink"));
        wrapper.orderByDesc("create_time");

        Page<Symposium> resultPage = this.page(page, wrapper);
        return new PageResult<>(resultPage.getRecords(), resultPage.getTotal());
    }

    @Override
    public JsonResult read(Integer id) {
        if (id == null) {
            throw new ParameterException("参数对象为空");
        }

        Symposium symposium = baseMapper.selectById(id);
        return JsonResult.ok().setData(symposium);
    }

    @Override
    public JsonResult add(Symposium model) {
        if (model ==null){
            throw new ParameterException("参数对象为空");
        }

        model.setCreateTime(new Date());
        baseMapper.insert(model);
        return JsonResult.ok("添加成功");
    }

    @Override
    public JsonResult update(Symposium model) {
        if (model == null) {
            throw new ParameterException("参数对象为空");
        }

        if (model.getId() == null) {
            throw new ParameterException("参数对象id为空");
        }

        model.setUpdateTime(new Date());
        baseMapper.updateById(model);
        return JsonResult.ok("修改成功");
    }

    @Override
    public JsonResult delete(Integer[] ids) {
        if (ids == null) {
            throw new ParameterException("参数对象为空");
        }

        if (ids != null || ids.length > 0) {
            baseMapper.deleteBatchIds(Arrays.asList(ids));
        }
        return JsonResult.ok("删除成功");
    }

}