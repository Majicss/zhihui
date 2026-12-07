package com.egao.common.module.careerCounsel.service.impl;


import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.egao.common.component.wechat.WeChatUtils;
import com.egao.common.core.web.JsonResult;
import com.egao.common.module.careerCounsel.entity.CounselInformRecord;
import com.egao.common.module.careerCounsel.mapper.CounselInformRecordMapper;
import com.egao.common.module.careerCounsel.service.ICounselInformRecordService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.egao.common.core.Constants;

import java.util.Date;


/**
 *  服务实现类
 *
 * @author ly
 */
@Service
public class CounselInformRecordServiceImpl extends ServiceImpl<CounselInformRecordMapper, CounselInformRecord> implements ICounselInformRecordService {

    private final Integer SUCCESS = 0;
    private final Integer FAIL = 1;

    CounselInformRecordMapper counselInformRecordMapper;
    public CounselInformRecordServiceImpl(CounselInformRecordMapper counselInformRecordMapper) {
        this.counselInformRecordMapper = counselInformRecordMapper;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public JsonResult send(String[] xh, String content) {
        // 参数校验加强
        if (xh == null || xh.length == 0) {
            return JsonResult.error("学生学号为空");
        }

        // 创建主记录
        CounselInformRecord record = new CounselInformRecord();
        record.setContent(content);
        record.setXh(xh[0]);
        record.setCreateTime(new Date());
        baseMapper.insert(record);

        // 微信推送
        JsonResult pushResult = WeChatUtils.push(xh, content);

        // 解析推送结果
        Integer state = SUCCESS;
        String errorMsg = "";
        JSONObject resultData = JSONUtil.parseObj(pushResult.getData());

        if (pushResult.getCode() != Constants.RESULT_OK_CODE) {
            state = FAIL;
            errorMsg = pushResult.getMsg();
        } else if (!SUCCESS.equals(resultData.getStr("e"))) {
            state = FAIL;
            errorMsg = resultData.getStr("m");
        }

        // 记录明细（兼容原结构）
        record.setComment(JSONUtil.toJsonStr(pushResult.getData()));
        record.setState(state); // 新增状态字段
        record.setErrorMsg(errorMsg); // 新增错误信息字段
        baseMapper.updateById(record);

        // 返回结果增强
        return SUCCESS.equals(state) ?
                JsonResult.ok("发送成功") :
                JsonResult.error("发送失败: " + errorMsg);
    }

}