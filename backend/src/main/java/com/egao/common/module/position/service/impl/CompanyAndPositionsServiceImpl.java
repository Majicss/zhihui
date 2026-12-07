package com.egao.common.module.position.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.egao.common.core.exception.ParameterException;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.manage.CommonRefService;
import com.egao.common.module.company.constants.CompanyConstants;
import com.egao.common.module.position.constants.futureDemandEnum;
import com.egao.common.module.position.constants.isEmployedStudentsEnum;
import com.egao.common.module.position.constants.majorLevelEnum;
import com.egao.common.module.position.constants.visitWayEnum;
import com.egao.common.module.position.entity.CompanyAndPositions;
import com.egao.common.module.position.entity.UrgentMajorsItem;
import com.egao.common.module.position.entity.vo.CompanyAndPositionsListVo;
import com.egao.common.module.position.entity.vo.CompanyAndPositionsVo;
import com.egao.common.module.position.entity.vo.UrgentMajorVO;
import com.egao.common.module.position.mapper.CompanyAndPositionsMapper;
import com.egao.common.module.position.mapper.UrgentMajorsItemMapper;
import com.egao.common.module.position.service.ICompanyAndPositionsService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.egao.common.module.system.entity.College;
import com.egao.common.module.system.entity.Dict;
import com.egao.common.module.system.entity.User;
import com.egao.common.module.system.mapper.CollegeMapper;
import com.egao.common.module.system.mapper.UserRoleMapper;
import com.egao.common.module.system.service.DictService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author ld
 * @since 2025-07-02
 */
@Service
public class CompanyAndPositionsServiceImpl extends ServiceImpl<CompanyAndPositionsMapper, CompanyAndPositions> implements ICompanyAndPositionsService {

    @Autowired
    private UrgentMajorsItemMapper itemMapper;

    @Autowired
    private CommonRefService refService;

    @Autowired
    private CollegeMapper collegeMapper;

    @Autowired
    private DictService dictService;

    @Override
    public PageResult<CompanyAndPositionsListVo> allList(PageParam<CompanyAndPositions> page) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();;
        User curUser = (User) authentication.getPrincipal();
        QueryWrapper<CompanyAndPositions> wrapper = new QueryWrapper<>();
        wrapper.eq(page.getPageData().get("code") != null, "code", page.getPageData().get("code"));
        wrapper.like(page.getPageData().get("companyName") != null, "company_name", page.getPageData().get("companyName"));
        wrapper.like(page.getPageData().get("syszd") != null, "syszd", page.getPageData().get("syszd"));
//        wrapper.eq(page.getPageData().get("visitWay") != null,"visit_way", page.getPageData().get("visitWay"));
        //走访时间
        wrapper.ge(page.getPageData().get("beginDate") != null, "visit_time", page.getPageData().get("beginDate"));
        wrapper.le(page.getPageData().get("endDate") != null, "visit_time", page.getPageData().get("endDate"));
        wrapper.orderByAsc("visit_time");
        return new PageResult<>(models2vos(this.page(page, wrapper).getRecords()), page.getTotal());

    }

    @Override
    public PageResult<CompanyAndPositionsListVo> collegeList(PageParam<CompanyAndPositions> page) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();;
        User curUser = (User) authentication.getPrincipal();
        QueryWrapper<CompanyAndPositions> wrapper = new QueryWrapper<>();
        wrapper.eq("code", curUser.getCollegeCode());
        wrapper.like(page.getPageData().get("companyName") != null, "company_name", page.getPageData().get("companyName"));
        wrapper.like(page.getPageData().get("syszd") != null, "syszd", page.getPageData().get("syszd"));
//        wrapper.eq(page.getPageData().get("visitWay") != null,"visit_way", page.getPageData().get("visitWay"));
        //走访时间
        wrapper.ge(page.getPageData().get("beginDate") != null, "visit_time", page.getPageData().get("beginDate"));
        wrapper.le(page.getPageData().get("endDate") != null, "visit_time", page.getPageData().get("endDate"));
        wrapper.orderByAsc("visit_time");
        return new PageResult<>(models2vos(this.page(page, wrapper).getRecords()), page.getTotal());

    }

    @Override
    public JsonResult read(Integer id) {
        if (id == null) {
            throw new ParameterException("参数id异常");
        }
        CompanyAndPositions model = baseMapper.selectById(id);
        if (model == null) {
            throw new ParameterException("该专项行动电子台账已删除");
        }

        CompanyAndPositionsVo vo = new CompanyAndPositionsVo();
        BeanUtils.copyProperties(model, vo);

        List<Integer> ids = new LinkedList<>();
        if (!ids.contains(vo.getUserId())) {
            ids.add(vo.getId());
        }
        if (!ids.contains(vo.getCreateUser())) {
            ids.add(vo.getCreateUser());
        }
        if (!ids.contains(vo.getUpdateUser())) {
            ids.add(vo.getUpdateUser());
        }
        Map<Integer, User> map = refService.refUser(ids);
        model2vo(map, vo);

        QueryWrapper<UrgentMajorsItem> wrapper1 = new QueryWrapper<>();
        wrapper1.eq("major_id", model.getId());
        List<UrgentMajorsItem> list = itemMapper.selectList(wrapper1);
        List<UrgentMajorVO> items = new LinkedList<>();
        list.forEach(item -> {
            UrgentMajorVO urgentMajorVO = new UrgentMajorVO();
            BeanUtils.copyProperties(item, urgentMajorVO);
            urgentMajorVO.setMajorTypeName(majorLevelEnum.fromNum(item.getMajorType()));
            items.add(urgentMajorVO);
        });
        vo.setItems(items);

        vo.setNature(dictService.cacheLabel(CompanyConstants.NATURE_LIST_TYPE, model.getNature()));
        vo.setIndustry(dictService.cacheLabel(CompanyConstants.INDUSTRY_LIST_TYPE, model.getIndustry()));
        vo.setScale(dictService.cacheLabel(CompanyConstants.SCALE_LIST_TYPE, model.getScale()));
        vo.setVisitWays(visitWayEnum.fromNum(model.getVisitWay()));
        vo.setFutureDemand(futureDemandEnum.fromNum(model.getFutureTalentDemandTrend()));
        vo.setIsEmployed(isEmployedStudentsEnum.fromNum(model.getIsEmployedStudents()));

        College college = collegeMapper.selectOne(new QueryWrapper<College>().eq("code", model.getCode()));
        vo.setCollegeName(college.getName());
        return JsonResult.ok().setData(vo);
    }

    private void model2vo(Map<Integer, User> map, CompanyAndPositionsVo vo) {
        if (map.get(vo.getUserId()) != null) {
            vo.setUserCode(map.get(vo.getUserId()).getUsername());
            vo.setUserName(map.get(vo.getUserId()).getName());
        }
        if (map.get(vo.getUserId()) != null) {
            vo.setCreateUserCode(map.get(vo.getCreateUser()).getUsername());
            vo.setCreateUserName(map.get(vo.getCreateUser()).getName());
        }
        if (map.get(vo.getUserId()) != null) {
            vo.setUpdateUserCode(map.get(vo.getUpdateUser()).getUsername());
            vo.setUpdateUserName(map.get(vo.getUpdateUser()).getName());
        }
    }

    private List<CompanyAndPositionsListVo> models2vos(List<CompanyAndPositions> models) {
        LinkedList<CompanyAndPositionsListVo> vos = new LinkedList<>();
        List<String> codes = new LinkedList<>();
        models.forEach(model -> {
            CompanyAndPositionsListVo vo = new CompanyAndPositionsListVo();
            BeanUtils.copyProperties(model, vo);
            vo.setIndustry(dictService.cacheLabel(CompanyConstants.INDUSTRY_LIST_TYPE, model.getIndustry()));
            vo.setVisitWays(visitWayEnum.fromNum(model.getVisitWay()));
            if (StrUtil.isNotBlank(model.getCode()) && !codes.contains(model.getCode())) {
                codes.add(model.getCode());
            }
            vos.add(vo);
        });
        Map<String, College> map = refService.refCollege(codes);
        vos.forEach(vo -> {
            if (map.get(vo.getCode()) != null) {
                vo.setCollegeName(map.get(vo.getCode()).getName());
            }
        });
        return vos;
    }

    @Override
    public JsonResult getDict() {
        Map<String, Object> map = new HashMap<>(16);
        //获取单位详情字典

        List<Dict> natureList = dictService.cacheNatureList(CompanyConstants.NATURE_LIST_TYPE);
        map.put("natureList", natureList);

        List<Dict> industryList = dictService.cacheList(CompanyConstants.INDUSTRY_LIST_TYPE);
        map.put("industryList", industryList);

        List<Dict> syszdList = dictService.cacheList(CompanyConstants.SYSZD_LIST_TYPE);
        map.put("syszdList", syszdList);

        List<Dict> scaleList = dictService.cacheList(CompanyConstants.SCALE_LIST_TYPE);
        map.put("scaleList", scaleList);
        return JsonResult.ok().setData(map);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public JsonResult insert(CompanyAndPositionsVo param) {
        if (param == null) {
            throw new ParameterException("参数对象为空");
        }

        if (param.getCooperationContent().length() > 200){
            throw new ParameterException("达成合作内容长度超过200字");
        }
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User curUser = (User) authentication.getPrincipal();

        CompanyAndPositions model = new CompanyAndPositions();
        QueryWrapper<CompanyAndPositions> wrapper = new QueryWrapper<>();
        wrapper.eq("company_name", param.getCompanyName());
        CompanyAndPositions tem = baseMapper.selectOne(wrapper);
        if (tem == null) {
            BeanUtils.copyProperties(param, model);
            model.setUserId(curUser.getUserId());
            model.setCode(curUser.getCollegeCode());
            model.setCreateUser(curUser.getUserId());
            model.setUpdateUser(curUser.getUserId());
            model.setCreateTime(new Date());
            model.setUpdateTime(new Date());
            baseMapper.insert(model);
            param.getItems().forEach(item -> {
                UrgentMajorsItem urgentMajorsItem = new UrgentMajorsItem();
                BeanUtils.copyProperties(item, urgentMajorsItem);
                urgentMajorsItem.setMajorId(model.getId());
                urgentMajorsItem.setUserId(model.getUserId());
                urgentMajorsItem.setCode(model.getCode());
                urgentMajorsItem.setCompanyName(param.getCompanyName());
                urgentMajorsItem.setCreateTime(new Date());
                urgentMajorsItem.setUpdateTime(new Date());
                itemMapper.insert(urgentMajorsItem);
            });
        } else {
            return JsonResult.error("该专项行动电子台账已存在，请勿重复添加");
        }
        return JsonResult.ok(200, "添加成功");
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public JsonResult update(CompanyAndPositionsVo param) {
        if (param == null) {
            throw new ParameterException("参数对象为空");
        }
        if (param.getId() == null) {
            throw new ParameterException("参数对象id为空");
        }
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User curUser = (User) authentication.getPrincipal();
        CompanyAndPositions model = new CompanyAndPositions();
        BeanUtils.copyProperties(param, model);
        model.setUpdateUser(curUser.getUserId());
        model.setUpdateTime(new Date());
        baseMapper.updateById(model);
        param.getItems().forEach(item -> {
            UrgentMajorsItem urgentMajorsItem = new UrgentMajorsItem();
            urgentMajorsItem.setUserId(model.getUserId());
            urgentMajorsItem.setCode(model.getCode());
            BeanUtils.copyProperties(item, urgentMajorsItem);
            if (item.getUserId() == null) {
                itemMapper.insert(urgentMajorsItem);
            } else {
                urgentMajorsItem.setUpdateTime(new Date());
                itemMapper.updateById(urgentMajorsItem);
            }
        });
        if (param.getDeleteItems() != null) {
            itemMapper.deleteBatchIds(param.getDeleteItems());
        }
        return JsonResult.ok(200, "修改成功");
    }

    @Override
    @Transactional
    public JsonResult delete(Integer[] ids) {
        if (ids == null) {
            throw new ParameterException("参数对象为空");
        }
        if (ids != null || ids.length > 0) {
            baseMapper.deleteBatchIds(Arrays.asList(ids));
            QueryWrapper<UrgentMajorsItem> wrapper = new QueryWrapper<>();
            wrapper.in("major_id", ids);
            itemMapper.delete(wrapper);
        }
        return JsonResult.ok(200, "删除成功");
    }
}


