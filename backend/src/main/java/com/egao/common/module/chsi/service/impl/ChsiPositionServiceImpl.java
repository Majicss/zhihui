package com.egao.common.module.chsi.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.egao.common.core.exception.BusinessException;
import com.egao.common.core.web.JsonResult;
import com.egao.common.manage.CommonRefService;
import com.egao.common.module.chsi.constants.MyChsiConstants;
import com.egao.common.module.chsi.entity.*;
import com.egao.common.module.chsi.mapper.ChsiPositionMapper;
import com.egao.common.module.chsi.service.ChsiPositionService;
import com.egao.common.module.chsi.service.ChsiRecordService;
import com.egao.common.module.company.entity.Position;
import com.egao.common.module.company.mapper.PositionMapper;
import com.egao.common.module.company.service.CompanyService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.methods.PostMethod;
import org.apache.commons.httpclient.params.HttpMethodParams;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.AsyncResult;
import org.springframework.stereotype.Service;
import com.chsi.dataapi.sdk.support.ChsiKey;
import com.chsi.dataapi.sdk.util.ChsiEncrypt;
import com.chsi.dataapi.sdk.util.ChsiSignature;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import static cn.hutool.core.util.NumberUtil.parseInt;

/**
 * @Description:
 * @Author: Athrun
 * @Date: 2025/04/29
 * @Version 1.0
 */
@Service
@Slf4j
public class ChsiPositionServiceImpl extends ServiceImpl<ChsiPositionMapper, ChsiPosition> implements ChsiPositionService {


    @Autowired
    private CommonRefService commonRefService;

    @Autowired
    private CompanyService companyService;

    @Autowired
    private ChsiRecordService chsiRecordService;


    @Autowired
    private PositionMapper positionMapper;


    private BizParam getSrcParam(Integer mode) {
        BizPkg bizPkg = new BizPkg();
        bizPkg.setAppName(MyChsiConstants.APP_NAME);
        bizPkg.setMode(mode);
        bizPkg.setCustNum(MyChsiConstants.CUST_NUM);
        SimpleDateFormat format = new SimpleDateFormat("yyyyMMddHHmmssSSS");
        Calendar current = Calendar.getInstance();
        String timestamp = format.format(current.getTime());
        bizPkg.setTimeStamp(timestamp);
        BizParam param = new BizParam();
        param.setBizPackage(bizPkg);
        return param;

    }

    private PostMethod initPostReq(String url, String data) {
        PostMethod post = new PostMethod(url);
        post.setRequestHeader("Authorization", MyChsiConstants.AUTH_CODE);
        post.setRequestHeader("Content-type", "application/json");
        post.setRequestBody(data);
        post.getParams().setParameter(HttpMethodParams.HTTP_CONTENT_CHARSET, "UTF-8");
        return post;
    }

    private BizParam getApplyResp(Integer mode) throws Exception {
        BizParam srcParam = getSrcParam(mode);
        String sign = ChsiSignature.sign(JSON.toJSONString(srcParam.getBizPackage()), MyChsiConstants.PRIVATE_SCH_KEY);
        srcParam.setSign(sign);

        PostMethod post = initPostReq(MyChsiConstants.APPLY_URL, JSON.toJSONString(srcParam));
        HttpClient httpClient = new HttpClient();
        int status = httpClient.executeMethod(post);
        if (200 != status) {
            throw new Exception("Apply申请异常:" + status);
        }
        String applyResponse = post.getResponseBodyAsString();
        BizParam respApply = JSON.parseObject(applyResponse, BizParam.class);
        JSONObject json = JSON.parseObject(applyResponse);
        String strBizPackage = json.get("bizPackage").toString();
        String respSign = json.get("sign").toString();
        boolean checkResult = ChsiSignature.signVerify(strBizPackage, respSign, MyChsiConstants.PUBLIC_CHSI_KEY);
//        System.out.println("Apply验证结果:" + checkResult);
        return respApply;
    }

    private BizParam makeData(Integer mode, BaseParam param) throws Exception {
        BizParam respApply = getApplyResp(mode);
        param.setRandNum(respApply.getBizPackage().getRandNum());

        String decryptAESKey = ChsiKey.generateAESSecretKey();
        String encryptAESKey = ChsiEncrypt.rsaEncryptWithPrivateKey(decryptAESKey, MyChsiConstants.PRIVATE_SCH_KEY);
        String encryptData = ChsiEncrypt.encryptContent(JSON.toJSONString(param), decryptAESKey);
        BizParam srcParam = getSrcParam(mode);
        srcParam.getBizPackage().setBizSerialNum(respApply.getBizPackage().getBizSerialNum());
        String sign = ChsiSignature.sign(JSON.toJSONString(srcParam.getBizPackage()), MyChsiConstants.PRIVATE_SCH_KEY);
        srcParam.setData(encryptData);
        srcParam.setKey(encryptAESKey);
        srcParam.setSign(sign);
        return srcParam;
    }

    private BizParam sendData(BizParam srcParam) throws Exception {
//        System.out.println("报送参数: " + JSON.toJSONString(srcParam));
        PostMethod post = initPostReq(MyChsiConstants.DATAOPT_URL, JSON.toJSONString(srcParam));
        HttpClient httpClient = new HttpClient();
        int status = httpClient.executeMethod(post);
        if (200 != status) {
            throw new Exception("Data报送异常::" + status);
        }
        String strResp = post.getResponseBodyAsString();
//        System.out.println("报送结果: " + strResp);
        BizParam resp = JSON.parseObject(strResp, BizParam.class);
        JSONObject json = JSON.parseObject(strResp);
        String strBizPackage = json.get("bizPackage").toString();
        String respSign = json.get("sign").toString();
        boolean checkResult = ChsiSignature.signVerify(strBizPackage, respSign, MyChsiConstants.PUBLIC_CHSI_KEY);
//        System.out.println("Data验证结果:" + checkResult);
        return resp;
    }

    private BizParam extractRes(String qrySerialNum) throws Exception {
        BizParam respApply = getApplyResp(0);
        BizParam srcParam = getSrcParam(0);
        srcParam.getBizPackage().setBizSerialNum(respApply.getBizPackage().getBizSerialNum());
        srcParam.getBizPackage().setQrySerialNum(qrySerialNum);
        String sign = ChsiSignature.sign(JSON.toJSONString(srcParam.getBizPackage()), MyChsiConstants.PRIVATE_SCH_KEY);
        srcParam.setSign(sign);
        return sendData(srcParam);
    }

    protected BizParam add(ChsiPosition param) throws Exception {
        BizParam srcParam = makeData(1, param);
        BizParam resp = sendData(srcParam);;
        return extractRes(resp.getBizPackage().getBizSerialNum());
    }

    protected BizParam update(ChsiPosition param) throws Exception {
        BizParam srcParam = makeData(2, param);
        BizParam resp = sendData(srcParam);
        return extractRes(resp.getBizPackage().getBizSerialNum());
    }

    protected BizParam offline(OfflineParam param) throws Exception {
        BizParam srcParam = makeData(3, param);
        BizParam resp = sendData(srcParam);
        return extractRes(resp.getBizPackage().getBizSerialNum());
    }

    protected BizParam download(DownloadParam param) throws Exception {
        BizParam srcParam = makeData(4, param);
        BizParam resp = sendData(srcParam);
        return extractRes(resp.getBizPackage().getBizSerialNum());
    }

    @Override
    @Async
    public Future<String> addAndAfter(ChsiPosition chsiPosition) {
        try {
            BizParam result = add(chsiPosition);
            String info = afterModify(chsiPosition.getJobId(), result, MyChsiConstants.CHSI_RECORD_TYPE_ADD);
            return new AsyncResult<>(info);
        } catch (Exception e) {
            log.error("上报新增失败 - ChsiServiceImpl - add", e);
            setRecordWait(chsiPosition.getJobId(), "{error:'上报新增重回等待'}", MyChsiConstants.CHSI_RECORD_TYPE_ADD);
            throw new BusinessException("上报新增失败");
        }
    }

    @Async
    @Override
    public void addAndAfterList(List<ChsiPosition> chsiPositions) {
        Integer successCnt = 0;
        for(ChsiPosition chsiPosition: chsiPositions){
            try {
                Future<String> futureAdd = addAndAfter(chsiPosition);
                String addInfo = futureAdd.get(10, TimeUnit.SECONDS);
                if(addInfo.contains("00000000")){
                    successCnt++;
                }
            } catch (Exception e) {
                log.error("上报新增失败 - ChsiServiceImpl - add", e);
                setRecordWait(chsiPosition.getJobId(), "{error:'上报新增重回等待'}", MyChsiConstants.CHSI_RECORD_TYPE_ADD);
            }
        }
        log.info("一共有"+chsiPositions.size()+"例，"+"成功了"+successCnt+"例。");
    }

    private String afterModify(String jobId, BizParam result, Integer type) {
        String returnStr = JSON.toJSONString(result.getBizPackage());
        if(result.getBizPackage().getOptResult().equals(MyChsiConstants.OPT_RESULT_OK)) {
            ChsiRecord chsiRecord = new ChsiRecord();
            chsiRecord.setJobId(jobId);
            chsiRecord.setType(type);
            chsiRecord.setState(MyChsiConstants.CHSI_RECORD_STATE_SUCCESS);
            chsiRecord.setInfoReturn(returnStr);
            chsiRecordService.update(chsiRecord, new QueryWrapper<ChsiRecord>().eq("job_id",chsiRecord.getJobId()));
            Position  positionUpdate = new Position();
            positionUpdate.setChsiFlag(MyChsiConstants.CHSI_FLAG_REPORT);
            positionUpdate.setId(parseInt(jobId));
            positionMapper.updateById(positionUpdate);
        }else{
            ChsiRecord chsiRecord = new ChsiRecord();
            chsiRecord.setJobId(jobId);
            chsiRecord.setType(type);
            chsiRecord.setState(MyChsiConstants.CHSI_RECORD_STATE_FAILED);
            chsiRecord.setInfoReturn(returnStr);
            chsiRecordService.update(chsiRecord, new QueryWrapper<ChsiRecord>().eq("job_id",chsiRecord.getJobId()));
        }
        return returnStr;
    }


    @Override
    @Async
    public Future<String> updateAndAfter(ChsiPosition chsiPosition) {
        try {
            BizParam result = update(chsiPosition);
            String info = afterModify(chsiPosition.getJobId(), result,MyChsiConstants.CHSI_RECORD_TYPE_UPDATE);
            return new AsyncResult<>(info);
        }
        catch (Exception e){
            log.error("上报更新失败 - ChsiServiceImpl - update", e);
            setRecordWait(chsiPosition.getJobId(), "{error:'上报更新重回等待'}", MyChsiConstants.CHSI_RECORD_TYPE_UPDATE);
            throw new BusinessException("上报更新失败");
        }
    }

    @Override
    @Async
    public Future<String> offlineAndAfter(OfflineParam param) {
        try {
            BizParam result = offline(param);
            String info = afterModify(param.getJobId(), result, MyChsiConstants.CHSI_RECORD_TYPE_OFFLINE);
            return new AsyncResult<>(info);

        }catch (Exception e){
            log.error("下线职位失败 - ChsiServiceImpl - offline", e);
            setRecordWait(param.getJobId(), "{error:'上报下线重回等待'}", MyChsiConstants.CHSI_RECORD_TYPE_OFFLINE);
            throw new BusinessException("上报下线失败");
        }
    }


    @Override
    public void setRecordWait(String jobId, String info, Integer type){
        ChsiRecord record = new ChsiRecord();
        record.setJobId(jobId);
        record.setState(MyChsiConstants.CHSI_RECORD_STATE_WAIT);
        record.setInfoReturn(info);
        record.setType(type);
        chsiRecordService.update(record, new QueryWrapper<ChsiRecord>().eq("job_id",record.getJobId()));
    }

    @Override
    public JsonResult downloadAndAfter(String startTime, String endTime) {
        try {
            DownloadParam param = new DownloadParam();
            param.setStartTime(startTime);
            param.setEndTime(endTime);
            BizParam bizParam = download(param);
            return JsonResult.ok().setData(bizParam);
        } catch (Exception e) {
            throw new BusinessException("从学信网下载职位信息失败");
        }
    }

    @Override
    public ChsiPosition transPosition2ChsiPosition(Position position){
        ChsiPosition chsiPosition = new ChsiPosition();
        BeanUtil.copyProperties(position, chsiPosition);
        chsiPosition.setJobId(position.getId()+"");
        chsiPosition.setJobName(position.getName());
        chsiPosition.setRecruitType("0");
        chsiPosition.setLowMonthPay(transformInteger2MonthPay(position.getSalaryMin()));
        chsiPosition.setHighMonthPay(transformInteger2MonthPay(position.getSalaryMax()));
        chsiPosition.setHeadCnt(parseFirstPositiveInt(position.getNumber())+"");

        if(StrUtil.isBlank(chsiPosition.getHighMonthPay())){
            chsiPosition.setHighMonthPay("99.9");
        }
        if(StrUtil.isBlank(chsiPosition.getLowMonthPay())){
            chsiPosition.setLowMonthPay("0.1");
        }
        return chsiPosition;


    }

    private String transformInteger2MonthPay(Integer val){
        if (val == null) {
            return null;
        }
        double salaryInK = val / 1000.0;

        // 使用String.format格式化数字：保留两位小数，四舍五入
        // 格式化为字符串并添加"k"后缀

        return String.format("%.1f", salaryInK);
    }

    private static int parseFirstPositiveInt(String str) {
        if (str == null || str.isEmpty()) {
            return 1; // 空字符串或null返回1
        }

        StringBuilder numStr = new StringBuilder(); // 存储连续数字字符
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (Character.isDigit(c)) {
                numStr.append(c); // 遇到数字字符，添加到序列
            } else if (numStr.length() > 0) {
                break; // 已有数字序列时遇到非数字字符，结束遍历
            }
            // 若未开始记录数字序列，跳过非数字字符
        }

        // 处理提取的数字序列
        if (numStr.length() > 0) {
            try {
                int num = Integer.parseInt(numStr.toString());
                return num > 0 ? num : 1; // 大于0时返回num，否则返回1
            } catch (NumberFormatException e) {
                return 1; // 转换失败（如超过int范围）时返回1
            }
        }
        return 1; // 无数字序列时返回1
    }





}
