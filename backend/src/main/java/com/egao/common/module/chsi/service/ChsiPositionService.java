package com.egao.common.module.chsi.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.module.chsi.entity.ChsiPosition;
import com.egao.common.module.chsi.entity.DownloadParam;
import com.egao.common.module.chsi.entity.OfflineParam;
import com.egao.common.module.company.entity.Position;

import java.util.List;
import java.util.concurrent.Future;

public interface ChsiPositionService extends IService<ChsiPosition> {

    Future<String> addAndAfter(ChsiPosition chsiPosition);

    Future<String> updateAndAfter(ChsiPosition chsiPosition);

    Future<String> offlineAndAfter(OfflineParam param);

    ChsiPosition transPosition2ChsiPosition(Position position);

    void setRecordWait(String jobId, String info, Integer type);

    JsonResult downloadAndAfter(String startTime, String endTime);

    void addAndAfterList(List<ChsiPosition> chsiPositions);

}
