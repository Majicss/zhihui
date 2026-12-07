package com.egao.common.module.pepesi.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.egao.common.core.exception.ParameterException;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.pepesi.entity.PepsiStudentProgress;
import com.egao.common.module.pepesi.mapper.PepsiStudentProgressMapper;
import com.egao.common.module.pepesi.service.PepsiStudentProgressService;
import org.springframework.stereotype.Service;

import java.util.Arrays;


/**
 *  服务实现类
 *
 * @author sneepy
 */
@Service
public class PepsiStudentProgressServiceImpl extends ServiceImpl<PepsiStudentProgressMapper, PepsiStudentProgress> implements PepsiStudentProgressService {

    @Override
    public PageResult<PepsiStudentProgress> list(PageParam<PepsiStudentProgress> page) {
        return new PageResult<>(this.page(page).getRecords(), page.getTotal());
    }

    @Override
    public JsonResult read(Integer id) {
        if (id == null) {
            throw new ParameterException("参数对象为空");
        }

        PepsiStudentProgress pepsiStudentProgress = baseMapper.selectById(id);
        return JsonResult.ok().setData(pepsiStudentProgress);
    }

    @Override
    public JsonResult add(PepsiStudentProgress pepsiStudentProgress) {
        if (pepsiStudentProgress ==null){
            throw new ParameterException("参数对象为空");
        }

        baseMapper.insert(pepsiStudentProgress);
        return JsonResult.ok("添加成功");
    }

    @Override
    public JsonResult update(PepsiStudentProgress pepsiStudentProgress) {
        if (pepsiStudentProgress == null) {
            throw new ParameterException("参数对象为空");
        }

        if (pepsiStudentProgress.getId() == null) {
            throw new ParameterException("参数对象id为空");
        }

        baseMapper.updateById(pepsiStudentProgress);
        return JsonResult.ok("修改成功");
    }

    @Override
    public JsonResult delete(Integer[] ids) {
        if (ids == null) {
            throw new ParameterException("参数对象为空");
        }

        if (ids != null && ids.length > 0) {
            baseMapper.deleteBatchIds(Arrays.asList(ids));
        }
        return JsonResult.ok("删除成功");
    }


    @Override
    public void updateProgress(Integer studentId, Integer finishCount){
        PepsiStudentProgress Pepsiprogress = baseMapper.selectOne(new QueryWrapper<PepsiStudentProgress>().eq("student_id", studentId));
        if(Pepsiprogress != null) {
            Pepsiprogress.setFinishCnt(finishCount);
            baseMapper.updateById(Pepsiprogress);
        }else{
            Pepsiprogress = new PepsiStudentProgress();
            Pepsiprogress.setStudentId(studentId);
            Pepsiprogress.setFinishCnt(finishCount);
            baseMapper.insert(Pepsiprogress);
        }

    }
}