package com.egao.common.publicly.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.outer.entity.OuterMutual;
import com.egao.common.module.outer.entity.vo.OuterMutualQueryVO;
import com.egao.common.publicly.entity.PubliclyCareerVO;
import com.egao.common.publicly.mapper.PubliclyOuterMutualMapper;
import com.egao.common.publicly.service.PubliclyOuterMutualService;
import com.egao.common.publicly.utils.CalendarUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * 首页校外双选会接口实现类
 *
 * @author pyx
 */
@Service
public class PubliclyOuterMutualServiceImpl extends ServiceImpl<PubliclyOuterMutualMapper, OuterMutual> implements PubliclyOuterMutualService {
    @Override
    public List<PubliclyCareerVO> listPage(PageParam<PubliclyCareerVO> pageParam) {
        CalendarUtils.putTime(pageParam);
        return baseMapper.listPage(pageParam);
    }

    @Override
    public OuterMutual getId(Integer id) {
        OuterMutual outerMutual = baseMapper.selectById(id);

        if (outerMutual == null) {
            return new OuterMutual();
        }

        //更新点击量
        if (outerMutual.getHits() == null) {
            outerMutual.setHits(0);
        }
        outerMutual.setHits(outerMutual.getHits() + 1);
        baseMapper.updateById(outerMutual);

        return outerMutual;
    }

    @Override
    public Integer allHists(HashMap<String, String> createTimeMap) {
        return baseMapper.allHists(createTimeMap);
    }



    @Override
    public JsonResult queryOuterMutualFromTitle(String title, Integer outerMutualId) {

        if(outerMutualId != null){
            OuterMutual outerMutual = getById(outerMutualId);
            if(outerMutual == null){
                return JsonResult.ok("查询校外双选会成功").setData(new ArrayList<>());
            }
            OuterMutualQueryVO outerMutualQueryVO = new OuterMutualQueryVO();
            BeanUtil.copyProperties(outerMutual, outerMutualQueryVO);
            List<OuterMutualQueryVO> outerMutualQueryVOs = new ArrayList<>();
            outerMutualQueryVOs.add(outerMutualQueryVO);
            return JsonResult.ok("查询校外双选会成功").setData(outerMutualQueryVOs);
        }

        if(StrUtil.isBlank(title)){
            return JsonResult.ok("查询校外双选会成功").setData(new ArrayList<>());
        }
        QueryWrapper<OuterMutual> outerMutualQueryWrapper = new QueryWrapper<OuterMutual>()
                .select("id","title","organizer","hold_time","hold_address")
                .like("title", "%"+title+"%")
                .eq("deleted",0)
                .orderByDesc("hold_time")
                .last("LIMIT 10");
        List<OuterMutual> outerMutuals = baseMapper.selectList(outerMutualQueryWrapper);
        List<OuterMutualQueryVO> outerMutualQueryVOS = new ArrayList<>();
        for (OuterMutual outerMutual : outerMutuals) {
            OuterMutualQueryVO outerMutualQueryVO = new OuterMutualQueryVO();
            BeanUtil.copyProperties(outerMutual, outerMutualQueryVO);
            outerMutualQueryVOS.add(outerMutualQueryVO);
        }
        return JsonResult.ok("查询校外双选会成功").setData(outerMutualQueryVOS);
    }
}
