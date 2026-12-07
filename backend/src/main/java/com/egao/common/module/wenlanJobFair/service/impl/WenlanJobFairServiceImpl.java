package com.egao.common.module.wenlanJobFair.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.egao.common.core.exception.ParameterException;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.system.entity.College;
import com.egao.common.module.system.entity.User;
import com.egao.common.module.system.mapper.CollegeMapper;
import com.egao.common.module.wenlanJobFair.entity.WenlanJobFair;
import com.egao.common.module.wenlanJobFair.entity.WenlanJobFairVo;
import com.egao.common.module.wenlanJobFair.mapper.WenlanJobFairMapper;
import com.egao.common.module.wenlanJobFair.service.IWenlanJobFairService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;


/**
 * 文澜职汇活动信息表 服务实现类
 *
 * @author ly
 */
@Service
public class WenlanJobFairServiceImpl extends ServiceImpl<WenlanJobFairMapper, WenlanJobFair> implements IWenlanJobFairService {
    private static final Integer IS_JOINT = 1;
    private static final Integer NOT_JOINT = 0;

    private CollegeMapper collegeMapper;

    @Autowired
    public WenlanJobFairServiceImpl(CollegeMapper collegeMapper) {
        this.collegeMapper = collegeMapper;
    }


    @Override
    public PageResult<WenlanJobFairVo> collegeList(PageParam<WenlanJobFair> page) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User curUser = (User) authentication.getPrincipal();
        String collegeCode = curUser.getCollegeCode();

        QueryWrapper<WenlanJobFair> wrapper = new QueryWrapper<>();
        wrapper.eq("college_code",collegeCode);
        wrapper.like(page.getPageData().get("activityName") != null, "activity_name", page.getPageData().get("activityName"));
        wrapper.ge(page.getPageData().get("beginDate") != null, "event_time", page.getPageData().get("beginDate"));
        wrapper.lt(page.getPageData().get("endDate") != null, "event_time", page.getPageData().get("endDate"));
        wrapper.like(page.getPageData().get("companyName") != null, "company_name", page.getPageData().get("companyName"));
        wrapper.eq(page.getPageData().get("isJoint") != null,"is_joint",page.getPageData().get("isJoint"));
        wrapper.eq(page.getPageData().get("jointCollegeCode") != null,"joint_college_code",page.getPageData().get("jointCollegeCode"));
        wrapper.eq(page.getPageData().get("newsLink") != null,"news_link",page.getPageData().get("newsLink"));
        wrapper.orderByDesc("event_time");

        // 执行分页查询
        Page<WenlanJobFair> resultPage = this.page(page, wrapper);

        // 转换为VO列表
        List<WenlanJobFairVo> voList = resultPage.getRecords().stream()
                .map(this::modelToVo) // 需要实现转换方法
                .collect(Collectors.toList());

        return new PageResult<>(voList, resultPage.getTotal());
    }

    @Override
    public JsonResult read(Integer id) {
        if (id == null) {
            throw new ParameterException("参数对象为空");
        }

        WenlanJobFair model = baseMapper.selectById(id);
        WenlanJobFairVo vo = modelToVo(model);

        return JsonResult.ok().setData(vo);
    }

    @Override
    public JsonResult add(WenlanJobFair model) {
        if (model ==null){
            throw new ParameterException("参数对象为空");
        }

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User curUser = (User) authentication.getPrincipal();
        String collegeCode = curUser.getCollegeCode();

        model.setCollegeCode(collegeCode);
        model.setCreateTime(new Date());

        baseMapper.insert(model);
        return JsonResult.ok("添加成功");
    }

    @Override
    public JsonResult update(WenlanJobFair model) {
        if (model == null) {
            throw new ParameterException("参数对象为空");
        }

        if (model.getId() == null) {
            throw new ParameterException("参数对象id为空");
        }

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User curUser = (User) authentication.getPrincipal();
        String collegeCode = curUser.getCollegeCode();

        if(model.getCollegeCode().equals(collegeCode)) {
            model.setUpdateTime(new Date());
            baseMapper.updateById(model);
            return JsonResult.ok("修改成功");
        }

        return JsonResult.error("只可修改所属学院相关信息！");
    }

    @Override
    public JsonResult delete(Integer[] ids) {
        if (ids == null) {
            throw new ParameterException("参数对象为空");
        }

        if (ids != null) {
            baseMapper.deleteBatchIds(Arrays.asList(ids));
        }
        return JsonResult.ok("删除成功");
    }

    /**
     * 指导中心端
     */
    @Override
    public PageResult<WenlanJobFairVo> list(PageParam<WenlanJobFair> page) {
        QueryWrapper<WenlanJobFair> wrapper = new QueryWrapper<>();
        wrapper.eq(page.getPageData().get("collegeCode") != null,"college_code", page.getPageData().get("collegeCode"));
        wrapper.like(page.getPageData().get("activityName") != null, "activity_name", page.getPageData().get("activityName"));
        wrapper.ge(page.getPageData().get("beginDate") != null, "event_time", page.getPageData().get("beginDate"));
        wrapper.lt(page.getPageData().get("endDate") != null, "event_time", page.getPageData().get("endDate"));
        wrapper.like(page.getPageData().get("companyName") != null, "company_name", page.getPageData().get("companyName"));
        wrapper.eq(page.getPageData().get("isJoint") != null,"is_joint",page.getPageData().get("isJoint"));
        wrapper.eq(page.getPageData().get("jointCollegeCode") != null,"joint_college_code",page.getPageData().get("jointCollegeCode"));
        wrapper.eq(page.getPageData().get("newsLink") != null,"news_link",page.getPageData().get("newsLink"));
        wrapper.orderByDesc("event_time");

        // 执行分页查询
        Page<WenlanJobFair> resultPage = this.page(page, wrapper);

        // 转换为VO列表
        List<WenlanJobFairVo> voList = resultPage.getRecords().stream()
                .map(this::modelToVo) // 需要实现转换方法
                .collect(Collectors.toList());

        return new PageResult<>(voList, resultPage.getTotal());
    }


    /**
     * 私有方法
     * @param model
     * @return
     */
    private WenlanJobFairVo modelToVo(WenlanJobFair model) {
        WenlanJobFairVo vo = new WenlanJobFairVo();
        BeanUtils.copyProperties(model, vo);

        College college = collegeMapper.selectOne(new QueryWrapper<College>().eq("code", vo.getCollegeCode()));
        vo.setCollegeName(college.getName());
        if(vo.getIsJoint() == IS_JOINT) {
            College jointCollege = collegeMapper.selectOne(new QueryWrapper<College>().eq("code", vo.getJointCollegeCode()));
            vo.setJointCollegeName(jointCollege.getName());
        }

        return vo;
    }


}