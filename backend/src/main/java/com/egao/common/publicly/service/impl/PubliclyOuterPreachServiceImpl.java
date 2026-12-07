package com.egao.common.publicly.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.outer.entity.OuterPreach;
import com.egao.common.module.outer.entity.vo.OuterPreachQueryVO;
import com.egao.common.publicly.entity.PubliclyCareerVO;
import com.egao.common.publicly.mapper.PubliclyOuterPreachMapper;
import com.egao.common.publicly.service.PubliclyOuterPreachService;
import com.egao.common.publicly.utils.CalendarUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * 校外宣讲会
 *
 * @author pyx
 */
@Service
public class PubliclyOuterPreachServiceImpl extends ServiceImpl<PubliclyOuterPreachMapper, OuterPreach> implements PubliclyOuterPreachService {
    @Override
    public List<PubliclyCareerVO> listPage(PageParam<PubliclyCareerVO> pageParam) {
        CalendarUtils.putTime(pageParam);
        return baseMapper.listPage(pageParam);
    }

    @Override
    public OuterPreach getId(Integer id) {
        OuterPreach outerPreach = baseMapper.selectById(id);

        if (outerPreach == null) {
            return new OuterPreach();
        }

        //更新点击量
        if (outerPreach.getHits() == null) {
            outerPreach.setHits(0);
        }
        outerPreach.setHits(outerPreach.getHits() + 1);
        baseMapper.updateById(outerPreach);

        return outerPreach;
    }

    @Override
    public Integer allHists(HashMap<String, String> createTimeMap) {
        return baseMapper.allHists(createTimeMap);
    }


    @Override
    public JsonResult queryOuterPreachFromTitle(String title, Integer outerPreachId) {
        if(outerPreachId != null){
            OuterPreach outerPreach = getById(outerPreachId);
            if(outerPreach == null){
                return JsonResult.ok("查询校外宣讲会成功").setData(new ArrayList<>());
            }
            OuterPreachQueryVO outerPreachQueryVO = new OuterPreachQueryVO();
            BeanUtil.copyProperties(outerPreach, outerPreachQueryVO);
            List<OuterPreachQueryVO> outerPreachQueryVOs = new ArrayList<>();
            outerPreachQueryVOs.add(outerPreachQueryVO);
            return JsonResult.ok("查询校外宣讲会成功").setData(outerPreachQueryVOs);
        }
        if(StrUtil.isBlank(title)){
            return JsonResult.ok("查询校外宣讲会成功").setData(new ArrayList<>());
        }
        QueryWrapper<OuterPreach> outerPreachQueryWrapper = new QueryWrapper<OuterPreach>()
                .select("id","title","organizer","school_name","hold_time","hold_address")
                .like("title", "%"+title+"%")
                .eq("deleted",0)
                .orderByDesc("hold_time")
                .last("LIMIT 10");

        List<OuterPreach> outerPreaches = baseMapper.selectList(outerPreachQueryWrapper);

        List<OuterPreachQueryVO> outerPreachQueryVOs = new ArrayList<>();

        for( OuterPreach outerPreach : outerPreaches) {
            OuterPreachQueryVO outerPreachQueryVO = new OuterPreachQueryVO();
            BeanUtil.copyProperties(outerPreach, outerPreachQueryVO);
            outerPreachQueryVOs.add(outerPreachQueryVO);
        }
        return JsonResult.ok("查询校外宣讲会成功").setData(outerPreachQueryVOs);
    }
}
