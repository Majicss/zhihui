package com.egao.common.module.graduateExam.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.egao.common.core.exception.ParameterException;
import com.egao.common.core.web.JsonResult;
import com.egao.common.module.graduateExam.entity.GraduationUpdateTime;
import com.egao.common.module.graduateExam.entity.vo.GraduationUpdateTimeVo;
import com.egao.common.module.graduateExam.mapper.GraduationUpdateTimeMapper;
import com.egao.common.module.graduateExam.service.IGraduationUpdateTimeService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author ld
 * @since 2025-11-11
 */
@Service
public class GraduationUpdateTimeServiceImpl extends ServiceImpl<GraduationUpdateTimeMapper, GraduationUpdateTime> implements IGraduationUpdateTimeService {

    @Override
    public JsonResult listAll() {
        QueryWrapper<GraduationUpdateTime> queryWrapper = new QueryWrapper<GraduationUpdateTime>().orderByDesc("year_id")
                .orderByAsc("stage");
        List<GraduationUpdateTime> timeList = baseMapper.selectList(queryWrapper);
        List<GraduationUpdateTimeVo> vos = new ArrayList<>();
        timeList.forEach(time -> {
            GraduationUpdateTimeVo vo = new GraduationUpdateTimeVo();
            BeanUtil.copyProperties(time, vo);
            switch (time.getStage()) {
                case 1:
                    vo.setStageName("报名阶段");
                    break;
                case 2:
                    vo.setStageName("初试阶段");
                    break;
                case 3:
                    vo.setStageName("复试阶段");
            }
            vos.add(vo);
        });
        return JsonResult.ok().setData(vos);
    }

    @Override
    public JsonResult delete(Integer[] ids) {
        if (ids == null) {
            throw  new ParameterException("参数对象为空");
        }

        if (ids.length > 0) {
            baseMapper.deleteBatchIds(Arrays.asList(ids));
        }

        return JsonResult.ok("时间段已删除");
    }
}
