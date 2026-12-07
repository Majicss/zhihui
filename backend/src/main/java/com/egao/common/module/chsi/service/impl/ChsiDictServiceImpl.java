package com.egao.common.module.chsi.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.egao.common.module.chsi.constants.MyChsiConstants;
import com.egao.common.module.chsi.entity.ChsiDict;
import com.egao.common.module.chsi.entity.ChsiRecord;
import com.egao.common.module.chsi.mapper.ChsiDictMapper;
import com.egao.common.module.chsi.mapper.ChsiRecordMapper;
import com.egao.common.module.chsi.service.ChsiDictService;
import com.egao.common.module.chsi.service.ChsiRecordService;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Description:
 * @Author: Athrun
 * @Date: 2025/04/29
 * @Version 1.0
 */
@Service
public class ChsiDictServiceImpl extends ServiceImpl<ChsiDictMapper, ChsiDict> implements ChsiDictService {

    @Override
    public Map<String, String> getDictMap(String type) {
        QueryWrapper<ChsiDict> queryWrapper = new QueryWrapper<ChsiDict>()
                .eq("type", type);
        List<ChsiDict> list = baseMapper.selectList(queryWrapper);

        Map<String,String> result = new HashMap<>();

        for (ChsiDict chsiDict : list) {
            result.put(chsiDict.getValue(), chsiDict.getLabel());
        }
        return result;
    }

    @Override
    public Map<String, Map<String, String>> getAllChsiMaps() {
        Map<String,Map<String,String>> resultMap = new HashMap<>();
        //companyScale
        Map<String,String> companyScaleMap = getDictMap(MyChsiConstants.CHSI_DICT_TYPE_COMPANY_SCALE);
        resultMap.put("companyScale",companyScaleMap);
        //companyType
        Map<String,String> companyTypeMap = getDictMap(MyChsiConstants.CHSI_DICT_TYPE_COMPANY_TYPE);
        resultMap.put("companyType",companyTypeMap);
        //areaCode
        Map<String,String> areaCodeMap = getDictMap(MyChsiConstants.CHSI_DICT_TYPE_AREA_CODE);
        resultMap.put("areaCode",areaCodeMap);
        //industry
        Map<String,String> industryMap = getDictMap(MyChsiConstants.CHSI_DICT_TYPE_INDUSTRY);
        resultMap.put("industry",industryMap);
        //categoryCode
        Map<String,String> categoryCodeMap = getDictMap(MyChsiConstants.CHSI_DICT_TYPE_CATEGORY_CODE);
        resultMap.put("categoryCode",categoryCodeMap);
        //optResultCode
        Map<String,String> optResultCodeMap = getDictMap(MyChsiConstants.CHSI_DICT_TYPE_OPT_RESULT_CODE);
        resultMap.put("optResultCode",optResultCodeMap);
        //degreeType
        Map<String,String> degreeTypeMap = getDictMap(MyChsiConstants.CHSI_DICT_TYPE_DEGREE_TYPE);
        resultMap.put("degreeType",degreeTypeMap);
        //jobType
        Map<String,String> jobTypeMap = getDictMap(MyChsiConstants.CHSI_DICT_TYPE_JOB_TYPE);
        resultMap.put("jobType",jobTypeMap);
        return resultMap;
    }
}
