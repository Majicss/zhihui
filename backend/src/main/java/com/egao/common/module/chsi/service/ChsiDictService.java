package com.egao.common.module.chsi.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.module.chsi.entity.ChsiDict;
import com.egao.common.module.chsi.entity.ChsiRecord;

import java.util.Map;

/**
 * @Description:
 * @Author: Athrun
 * @Date: 2025/04/29
 * @Version 1.0
 */
public interface ChsiDictService extends IService<ChsiDict> {

    Map<String,String> getDictMap(String type);

    Map<String,Map<String,String>> getAllChsiMaps();
}
