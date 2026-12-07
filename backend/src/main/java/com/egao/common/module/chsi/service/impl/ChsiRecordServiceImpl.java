package com.egao.common.module.chsi.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.chsi.dataapi.sdk.support.ChsiKey;
import com.chsi.dataapi.sdk.util.ChsiEncrypt;
import com.chsi.dataapi.sdk.util.ChsiSignature;
import com.egao.common.core.exception.BusinessException;
import com.egao.common.core.exception.ParameterException;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.manage.CommonRefService;
import com.egao.common.module.chsi.constants.MyChsiConstants;
import com.egao.common.module.chsi.entity.*;
import com.egao.common.module.chsi.mapper.ChsiPositionMapper;
import com.egao.common.module.chsi.mapper.ChsiRecordMapper;
import com.egao.common.module.chsi.service.ChsiPositionService;
import com.egao.common.module.chsi.service.ChsiRecordService;
import com.egao.common.module.company.entity.Company;
import com.egao.common.module.company.entity.Position;
import com.egao.common.module.company.entity.vo.PositionListVO;
import com.egao.common.module.company.mapper.CompanyMapper;
import com.egao.common.module.company.mapper.PositionMapper;
import com.egao.common.module.company.service.CompanyService;
import com.egao.common.module.company.utils.CompanyUtil;
import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.methods.PostMethod;
import org.apache.commons.httpclient.params.HttpMethodParams;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.AsyncResult;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.Future;
import java.util.stream.Collectors;

import static cn.hutool.core.util.NumberUtil.parseInt;

/**
 * @Description:
 * @Author: Athrun
 * @Date: 2025/04/29
 * @Version 1.0
 */
@Service
public class ChsiRecordServiceImpl extends ServiceImpl<ChsiRecordMapper, ChsiRecord> implements ChsiRecordService {

    @Autowired
    CompanyMapper companyMapper;

    @Autowired
    PositionMapper positionMapper;

    @Override
    public ChsiRecord getRecord(String jobId) {
        return baseMapper.selectOne(new QueryWrapper<ChsiRecord>().eq("job_id",jobId));
    }

    @Override
    public JsonResult detail(Integer id) {
        if(id == null){
            throw new ParameterException("id不能为空");
        }
        ChsiRecord chsiRecord = getById(id);
        if(chsiRecord == null){
            throw new BusinessException("职位记录不存在");
        }
        return JsonResult.ok().setData(chsiRecord);
    }

    @Override
    public List<ChsiRecord> listPage(PageParam<ChsiRecord> pageParam) {

        //申请时间
        Map<String, Object> pageData = pageParam.getPageData();
        Integer companyId = pageData.get("companyId") == null ? null :parseInt((String) pageData.get("companyId"));
        String infoReturn = (String) pageData.get("infoReturn");

        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
        Date updateTimeStart = null;
        Date updateTimeEnd = null;
        try {
            if(pageData.get("updateTimeStart") != null) {
                updateTimeStart = formatter.parse((String) pageData.get("updateTimeStart"));
            }
            if(pageData.get("updateTimeEnd") != null) {
                updateTimeEnd = formatter.parse((String) pageData.get("updateTimeEnd"));
            }
        }catch (ParseException e){
            throw new ParameterException("时间格式错误");
        }

        Integer state = pageData.get("state") == null ? null :parseInt((String) pageData.get("state"));
        Integer type = pageData.get("type") == null ? null :parseInt((String) pageData.get("type"));

        QueryWrapper<ChsiRecord> queryWrapper = new QueryWrapper<ChsiRecord>()
                .eq(companyId != null, "company_id", companyId)
                .lt(updateTimeEnd != null, "update_time", updateTimeEnd)
                .gt(updateTimeStart != null, "update_time",updateTimeStart)
                .eq(state != null, "state", state)
                .like(StrUtil.isNotBlank(infoReturn),"info_return","%"+infoReturn+"%")
                .eq(type != null, "type", type)
                .orderByDesc("update_time");

        List<ChsiRecord> chsiRecords = page(pageParam, queryWrapper).getRecords();
        if(CollectionUtil.isEmpty(chsiRecords)){
            return chsiRecords;
        }

        //获得公司名称
        List<Integer> companyIds = chsiRecords.stream().map(ChsiRecord::getCompanyId).distinct().collect(Collectors.toList());
        if(CollectionUtil.isEmpty(companyIds)){
            return chsiRecords;
        }
        List<Company> companyList = companyMapper.selectList(new QueryWrapper<Company>()
                .in("id",companyIds));
        Map<Integer,String> companyNameMap = new HashMap<>();
        for (Company company : companyList) {
            companyNameMap.put(company.getId(), company.getName());
        }
        for(ChsiRecord chsiRecord:chsiRecords){
            chsiRecord.setCompanyName(companyNameMap.get(chsiRecord.getCompanyId()));
        }

        //获得职位名称
        List<Integer> positionIds = chsiRecords.stream().map(ChsiRecord::getJobId).map(Integer::parseInt).distinct().collect(Collectors.toList());
        if(CollectionUtil.isEmpty(positionIds)){
            return chsiRecords;
        }
        List<Position> positions = positionMapper.selectList(new QueryWrapper<Position>()
                .in("id",positionIds));
        Map<Integer,String> positionNameMap = new HashMap<>();
        for(Position position:positions){
            positionNameMap.put(position.getId(), position.getName());
        }
        for(ChsiRecord chsiRecord:chsiRecords){
            chsiRecord.setPositionName(positionNameMap.get(parseInt(chsiRecord.getJobId())));
        }

        return chsiRecords;
    }

    @Override
    public JsonResult getRecordMap() {

        Map<Integer,String> recordTypeMap = new HashMap<>();
        recordTypeMap.put(0,"保存");
        recordTypeMap.put(1,"更新");
        recordTypeMap.put(2,"下线");

        Map<Integer,String> recordStateMap = new HashMap<>();
        recordStateMap.put(0,"待报");
        recordStateMap.put(1,"成功");
        recordStateMap.put(2,"失败");

        Map<String, Map<Integer,String>> result = new HashMap<>();
        result.put("recordType",recordTypeMap);
        result.put("recordState",recordStateMap);
        return JsonResult.ok("已获得职位记录表映射").setData(result);
    }

}
