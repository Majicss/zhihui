package com.egao.common.module.company.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.egao.common.core.exception.BusinessException;
import com.egao.common.core.exception.ParameterException;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.chsi.constants.MyChsiConstants;
import com.egao.common.module.chsi.entity.ChsiDict;
import com.egao.common.module.chsi.entity.ChsiPosition;
import com.egao.common.module.chsi.entity.ChsiRecord;
import com.egao.common.module.chsi.entity.OfflineParam;
import com.egao.common.module.chsi.service.ChsiDictService;
import com.egao.common.module.chsi.service.ChsiPositionService;
import com.egao.common.module.chsi.service.ChsiRecordService;
import com.egao.common.module.company.constants.CompanyConstants;
import com.egao.common.module.company.entity.Company;
import com.egao.common.module.company.entity.Position;
import com.egao.common.module.company.entity.vo.PositionFormVO;
import com.egao.common.module.company.entity.vo.PositionListVO;
import com.egao.common.module.company.mapper.PositionMapper;
import com.egao.common.module.company.service.CompanyService;
import com.egao.common.module.company.service.PositionService;
import com.egao.common.module.company.utils.CompanyUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import static cn.hutool.core.util.NumberUtil.parseInt;

/**
 * 职位信息(Recruit)表服务实现类
 *
 * @author dl
 */
@Slf4j
@Service
public class PositionServiceImpl extends ServiceImpl<PositionMapper, Position> implements PositionService {

    @Autowired
    private CompanyService companyService;

    @Autowired
    private ChsiPositionService chsiPositionService;

    @Autowired
    private ChsiRecordService chsiRecordService;

    @Autowired
    private ChsiDictService chsiDictService;

    @Override
    public List<PositionListVO> listPage(PageParam<PositionListVO> page) {
        //申请时间
        page = (PageParam<PositionListVO>) CompanyUtil.putApplyTime(page);
        if (page.get("userId") != null) {
            Company company = getCompanyByUserId((Integer) page.get("userId"));
            if (company != null) {
                page.put("companyId", company.getId());
            }
        }

        return baseMapper.listPage(page);
    }

    private String getMaxOfflineDateStr(Date date){

        // 2. 创建Calendar实例并设置时间
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);

        // 3. 添加60天
        calendar.add(Calendar.DAY_OF_YEAR, 59);
        calendar.add(Calendar.HOUR_OF_DAY,23);

        // 4. 将Calendar转换回Date
        Date futureDate = calendar.getTime();

        // 5. 创建日期格式化器
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
        return sdf.format(futureDate);
    }

    private String getNowOfflineDateStr(){
        Date now = new Date();
//        Calendar calendar = Calendar.getInstance();
//        calendar.setTime(date);
//        calendar.add(Calendar.DAY_OF_YEAR, 59);
//        calendar.add(Calendar.HOUR_OF_DAY,23);
//        Date futureDate = calendar.getTime();

        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
//        if(now.after(futureDate)){
//            return sdf.format(futureDate);
//        }else{
//            return sdf.format(now);
//        }
        return sdf.format(now);
    }

    @Override
    public JsonResult savePosition(PositionFormVO positionFormVO) {
        if (positionFormVO == null) {
            throw new ParameterException("职位为空");
        }

        Company company = getCompanyByUserId(positionFormVO.getCreateBy());
        if (company == null) {
            throw new BusinessException("单位不存在");
        }

        positionFormVO.setCompanyId(company.getId());
        System.out.println(positionFormVO.toString());


        //复制职位vo到实体
        Position position = transPositionForm2Position(positionFormVO,company);
        System.out.println(position.toString());

        //待审核
        position.setState(CompanyConstants.SUCCESS);
        //设置下线时间不超过创建时间两个月
        if(StrUtil.isBlank(position.getOfflineDate())){
            position.setOfflineDate(getMaxOfflineDateStr(new Date()));
        }
        if (save(position)) {
            ChsiPosition chsiPosition = chsiPositionService.transPosition2ChsiPosition(position);

            // 上报记录
            ChsiRecord chsiRecord = new ChsiRecord();
            chsiRecord.setJobId(chsiPosition.getJobId());
            chsiRecord.setType(MyChsiConstants.CHSI_RECORD_TYPE_ADD);
            chsiRecord.setState(MyChsiConstants.CHSI_RECORD_STATE_WAIT);
            chsiRecord.setCompanyId(company.getId());
            chsiRecordService.save(chsiRecord);

            chsiPositionService.addAndAfter(chsiPosition);
            return JsonResult.ok("提交成功");
        }
        return JsonResult.error("提交失败");
    }

    public Position transPositionForm2Position(PositionFormVO positionFormVO, Company company){
        Position position = new Position();
        BeanUtil.copyProperties(positionFormVO, position);
        position.setCompanyId(company.getId());
        position.setRecName(company.getName());
        position.setWebsite(company.getWebsite());
        position.setAreaCode(getAreaCodeFromAddress(positionFormVO.getAddress()));



        return position;
    }

    private String getAreaCodeFromAddress(String address){
        if(StrUtil.isBlank(address)){
            throw new ParameterException("地址不能为空");
        }
        String address1 = address.split(",")[0];

        Company company = new Company();
        company.setProvince("");
        company.setCity(address1.substring(0,2));
        return getAreaCodeFromCompany( company);
    }

    @Override
    public JsonResult updatePosition(PositionFormVO positionFormVO) {
        if(positionFormVO.getState() != null){
            throw new ParameterException("职位状态不允许修改");
        }
        Position position = checkFormData(positionFormVO);
        BeanUtil.copyProperties(positionFormVO, position);
        position.setAreaCode(getAreaCodeFromAddress(positionFormVO.getAddress()));
        position.setChsiFlag(MyChsiConstants.CHSI_FLAG_NOT_REPORT);
        position.setUpdateTime(null);
        position.setCreateTime(null);
        if (updateById(position)) {
            position = getById(position.getId());
            ChsiPosition chsiPosition = chsiPositionService.transPosition2ChsiPosition(position);

            // 上报记录
            ChsiRecord chsiRecord = new ChsiRecord();
            chsiRecord.setJobId(chsiPosition.getJobId());
            chsiRecord.setType(MyChsiConstants.CHSI_RECORD_TYPE_UPDATE);
            chsiRecord.setState(MyChsiConstants.CHSI_RECORD_STATE_WAIT);
            chsiRecord.setCompanyId(position.getCompanyId());
            if(!chsiRecordService.update(chsiRecord, new QueryWrapper<ChsiRecord>().eq("job_id",chsiPosition.getJobId()))){
                return JsonResult.error("不存在职位记录，考虑是不是记录已被删除，或者该职位为旧数据，尚未初始化。");
            }

            System.out.println("chsiPosition:"+chsiPosition.toString());
            // 更新至教育部
            chsiPositionService.updateAndAfter(chsiPosition);

            return JsonResult.ok("提交成功");
        }
        return JsonResult.error("提交失败");
    }

    @Override
    public JsonResult updatePositionState(PositionFormVO positionFormVO) {
        Position position = checkFormData(positionFormVO);
        //获取新state
        String newState = position.getState().equals(CompanyConstants.SUCCESS) ? CompanyConstants.FAILED : CompanyConstants.SUCCESS;

        ChsiRecord chsiRecord = chsiRecordService.getOne(new QueryWrapper<ChsiRecord>().eq("job_id",position.getId()));
        if(chsiRecord == null){
            throw new ParameterException("找不到对应JobId的ChsiRecord");
        }

        //上线
        if (CompanyConstants.SUCCESS.equals(newState)) {
            Position positionUpdate = new Position();
            positionUpdate.setState(newState);
            positionUpdate.setId(position.getId());
            positionUpdate.setChsiFlag(MyChsiConstants.CHSI_FLAG_NOT_REPORT);
            positionUpdate.setOfflineDate(getMaxOfflineDateStr(chsiRecord.getCreateTime()));

            if(updateById(positionUpdate)){
                // 更新ChsiRecord
                ChsiRecord chsiRecordUpdate = new ChsiRecord();
                chsiRecordUpdate.setJobId(position.getId()+"");
                chsiRecordUpdate.setState(MyChsiConstants.CHSI_RECORD_STATE_WAIT);
                chsiRecordUpdate.setType(MyChsiConstants.CHSI_RECORD_TYPE_ADD);
                chsiRecordUpdate.setCompanyId(position.getCompanyId());
                if(!chsiRecordService.update(chsiRecordUpdate, new QueryWrapper<ChsiRecord>().eq("job_id",chsiRecordUpdate.getJobId()))){
                    return JsonResult.ok("职位已生效，但是尚未上报。考虑是不是职位记录已被删除，或者该职位为旧数据，尚未初始化。");
                }
                // 重新上线至教育部
                ChsiPosition chsiPosition = chsiPositionService.transPosition2ChsiPosition(position);
                chsiPosition.setOfflineDate(getMaxOfflineDateStr(position.getCreateTime()));
                chsiPositionService.updateAndAfter(chsiPosition);
                return JsonResult.ok("职位已生效");

            }
        }
        //下线
        else {
            //职位更新
            Position positionUpdate = new Position();
            positionUpdate.setState(newState);
            positionUpdate.setId(position.getId());
            positionUpdate.setChsiFlag(MyChsiConstants.CHSI_FLAG_NOT_REPORT);
            //这里的下线时间是为没有下线成功时准备的，下线成功时没用。这里的OfflineDate方便uploadFailed方法上报后立刻下线
            positionUpdate.setOfflineDate(getNowOfflineDateStr());

            if(updateById(positionUpdate)){
                // 更新ChsiRecord
                ChsiRecord chsiRecordUpdate = new ChsiRecord();
                chsiRecordUpdate.setJobId(position.getId()+"");
                chsiRecordUpdate.setState(MyChsiConstants.CHSI_RECORD_STATE_WAIT);
                chsiRecordUpdate.setType(MyChsiConstants.CHSI_RECORD_TYPE_OFFLINE);
                chsiRecordUpdate.setCompanyId(position.getCompanyId());
                if(!chsiRecordService.update(chsiRecordUpdate, new QueryWrapper<ChsiRecord>().eq("job_id",chsiRecordUpdate.getJobId()))){
                    return JsonResult.ok("职位已失效，但是尚未上报。考虑是不是职位记录已被删除，或者该职位为旧数据，尚未初始化。");
                }
                // 远程下线
                OfflineParam offline = new OfflineParam();
                offline.setJobId(position.getId()+"");
                chsiPositionService.offlineAndAfter(offline);
                return JsonResult.ok("职位已失效");
            }
        }
        return JsonResult.error("提交失败");
    }

    @Override
    public JsonResult detail(Integer id) {
        if (id == null) {
            throw new ParameterException("职位编号为空");
        }

        Position position = getById(id);
        if (position == null) {
            throw new BusinessException("职位不存在");
        }

        PositionFormVO positionFormVO = new PositionFormVO();
        BeanUtil.copyProperties(position, positionFormVO);

        if(StrUtil.isNotBlank(position.getIndustry())) {
            Map<String, String> industryMap = chsiDictService.getDictMap(MyChsiConstants.CHSI_DICT_TYPE_INDUSTRY);
            positionFormVO.setIndustryName(industryMap.get(position.getIndustry()));
        }

        if(StrUtil.isNotBlank(position.getCategoryCode())) {
            Map<String,String> categoryCodeMap = chsiDictService.getDictMap(MyChsiConstants.CHSI_DICT_TYPE_CATEGORY_CODE);

            String[] categoryCodes = position.getCategoryCode().split(",");
            List<String> categoryNames = new ArrayList<>();
            for (String categoryCode : categoryCodes) {
                categoryNames.add(categoryCodeMap.get(categoryCode));
            }
            String categoryName = StrUtil.join(",", categoryNames);
            positionFormVO.setCategoryName(categoryName);
        }

        return JsonResult.ok("查询成功").setData(positionFormVO);
    }

    @Override
    public JsonResult list(Integer loginUserId) {
        if (loginUserId == null) {
            throw new ParameterException("用户编号不存在");
        }

        Company company = getCompanyByUserId(loginUserId);
        if (company == null) {
            throw new BusinessException("单位不存在");
        }

        List<Position> list = getPositionByCompanyId(company.getId());
        return JsonResult.ok("查询成功").setData(list);
    }

    /**
     * 检验修改数据
     * @param positionFormVO 职位表单
     * @return Position 职位
     */
    private Position checkFormData(PositionFormVO positionFormVO) {
        if (positionFormVO == null) {
            throw new ParameterException("职位为空");
        }

        if (positionFormVO.getId() == null) {
            throw new ParameterException("职位编号为空");
        }

        Position position = getById(positionFormVO.getId());
        if (position == null) {
            throw new BusinessException("职位不存在");
        }
        return position;
    }

    /**
     * 根据用户编号查询单位编号
     * @param userId 用户编号
     * @return Company 单位
     */
    @Override
    public Company getCompanyByUserId(Integer userId) {
        QueryWrapper<Company> qr = new QueryWrapper<>();
        qr.eq("user_id", userId);
        List<Company> list = companyService.list(qr);
        if (list != null && list.size() > 0) {
            return list.get(0);
        }
        return null;
    }

    @Override
    public List<Position> getPositionByCompanyId(Integer companyId) {
        QueryWrapper<Position> qw = new QueryWrapper();
        qw.eq("company_id", companyId).eq("state", CompanyConstants.NO_FOUND_COMPANY);
        return baseMapper.selectList(qw);
    }

    @Override
    public List<Position> getPositionByIds(String ids) {
        QueryWrapper<Position> qw = new QueryWrapper();
        qw.in("id", ids.split(","));
        return baseMapper.selectList(qw);
    }

    @Override
    public List<Position> getPositionNumber() {
        return baseMapper.selectNumberList();
    }


    @Override
    public JsonResult getChsiDictMap(){

        Map<String,Map<String,String>> resultMap = chsiDictService.getAllChsiMaps();

        return JsonResult.ok("获取到教育部字典").setData(resultMap);
    }



    @Override
    public JsonResult uploadAddPosition(Integer id) {
        if(id == null){
            throw new ParameterException("职位id不能为空");
        }
        Position position = getById(id);
        if(position == null){
            throw new ParameterException("Chsi职位不存在");
        }
        ChsiRecord chsiRecord = chsiRecordService.getRecord(id+"");
        if(chsiRecord == null){
            throw new ParameterException("Chsi职位记录不存在");
        }
        // 判断是否已经上报成功
//        if(chsiRecord.getState().equals(MyChsiConstants.CHSI_RECORD_STATE_SUCCESS)){
//            throw new BusinessException("Chsi职位已经上报成功，无需重复上报");
//        }

        ChsiPosition chsiPosition = chsiPositionService.transPosition2ChsiPosition(position);

        // 上报添加Chsi职位
        Future<String> future = chsiPositionService.addAndAfter(chsiPosition);
        // 阻塞获取结果
        try {
            future.get(10, TimeUnit.SECONDS);
        } catch (Exception e) {
            log.error("上报新增失败 - ChsiServiceImpl - add", e);
            chsiPositionService.setRecordWait(id+"", "{error:'上报新增重回等待'}", MyChsiConstants.CHSI_RECORD_TYPE_ADD);
            throw new BusinessException("Chsi职位上报新增失败");
        }


        return JsonResult.ok("教育部职位已重新上报新增");

    }

    @Override
    public JsonResult uploadUpdatePosition(Integer id) {
        if(id == null){
            throw new ParameterException("职位id不能为空");
        }
        Position position = getById(id);
        if(position == null){
            throw new ParameterException("Chsi职位不存在");
        }
        ChsiRecord chsiRecord = chsiRecordService.getRecord(id+"");
        if(chsiRecord == null){
            throw new ParameterException("Chsi职位记录不存在");
        }
        // 判断是否已经上报成功
//        if(chsiRecord.getState().equals(MyChsiConstants.CHSI_RECORD_STATE_SUCCESS)){
//            throw new BusinessException("Chsi职位已经上报成功，无需重复上报");
//        }

        ChsiPosition chsiPosition = chsiPositionService.transPosition2ChsiPosition(position);
        System.out.println("chsiPosition:"+chsiPosition.toString());
        // 上报修改Chsi职位
        Future<String> future = chsiPositionService.updateAndAfter(chsiPosition);
        // 阻塞获取结果
        try {
            future.get(10, TimeUnit.SECONDS);
        } catch (Exception e) {
            log.error("上报更新失败 - ChsiServiceImpl - update", e);
            chsiPositionService.setRecordWait(id+"", "{error:'上报更新重回等待'}", MyChsiConstants.CHSI_RECORD_TYPE_UPDATE);
            throw new BusinessException("Chsi职位上报更新失败");
        }
        return JsonResult.ok("教育部职位已重新上报更新");

    }

    @Override
    public JsonResult uploadOfflinePosition(Integer id) {

        if(id == null){
            throw new ParameterException("职位id不能为空");
        }
        Position position = getById(id);
        if(position == null){
            throw new ParameterException("Chsi职位不存在");
        }
        ChsiRecord chsiRecord = chsiRecordService.getRecord(id+"");
        if(chsiRecord == null){
            throw new ParameterException("Chsi职位记录不存在");
        }
        // 判断是否已经上报成功
//        if(chsiRecord.getState().equals(MyChsiConstants.CHSI_RECORD_STATE_SUCCESS)){
//            throw new BusinessException("Chsi职位已经上报成功，无需重复上报");
//        }

        // 上报修改Chsi职位
        OfflineParam offlineParam = new OfflineParam();
        offlineParam.setJobId(id+"");
        Future<String> future = chsiPositionService.offlineAndAfter(offlineParam);
        // 阻塞获取结果
        try {
            future.get(10, TimeUnit.SECONDS);
        } catch (Exception e) {
            log.error("上报下线失败 - ChsiServiceImpl - offline", e);
            chsiPositionService.setRecordWait(id+"", "{error:'上报下线重回等待'}", MyChsiConstants.CHSI_RECORD_TYPE_OFFLINE);
            throw new BusinessException("Chsi职位上报下线失败");
        }
        return JsonResult.ok("教育部职位已重新上报下线");
    }

    @Override
    public List<Integer> uploadOldPositions(PageParam<Position> pageParam) {

        String report = (String)pageParam.getPageData().get("report");

        Date createTimeStart = null;
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
        try {
            if(pageParam.getPageData().get("createTimeStart") != null) {
                createTimeStart = formatter.parse((String) pageParam.getPageData().get("createTimeStart"));
            }
        }catch (ParseException e){
            throw new ParameterException("时间格式错误");
        }

        List<Position> positions = page(pageParam,new QueryWrapper<Position>()
                .orderByAsc("id")
                .gt(createTimeStart != null,"create_time", createTimeStart)).getRecords();

        List<Integer> successIds = new ArrayList<>();
        List<ChsiPosition> chsiPositions = new ArrayList<>();
        for(Position position:positions) {
            Integer id = position.getId();
            //company
            Company company = companyService.getById(position.getCompanyId());
            if (company == null) {
                log.warn("uploadOldPositions company找不到 companyId:" + position.getCompanyId());
                continue;
            }
            //构建ChsiRecord
            ChsiRecord chsiRecord = new ChsiRecord();
            chsiRecord.setJobId(id + "");
            chsiRecord.setState(MyChsiConstants.CHSI_RECORD_STATE_WAIT);
            chsiRecord.setType(MyChsiConstants.CHSI_RECORD_TYPE_ADD);
            chsiRecord.setCompanyId(position.getCompanyId());
            if (!chsiRecordService.update(chsiRecord, new QueryWrapper<ChsiRecord>().eq("job_id", id + ""))) {
                if (!chsiRecordService.save(chsiRecord)) {
                    log.warn("uploadOldPositions chsiRecord保存失败 jobId:" + id);
                    continue;
                }
                chsiRecord = chsiRecordService.getById(chsiRecord.getId());
            } else {
                chsiRecord = chsiRecordService.getOne(new QueryWrapper<ChsiRecord>().eq("job_id", id + ""));
            }


            // 重构Position
            if (StrUtil.isBlank(position.getJobType())) {
                position.setJobType(getJobTypeFromType(position.getType()));
            }
            if (StrUtil.isBlank(position.getDegreeCode())) {
                position.setDegreeCode(getDegreeCodeFromDegree(position.getDegree()));
            }
            if (StrUtil.isBlank(position.getAreaCode())) {
                position.setAreaCode(getAreaCodeFromCompany(company));
            }
            position.setRecName(company.getName());
            position.setWebsite(company.getWebsite());
            position.setSourcesUrl(CompanyConstants.DEFAULT_SOURCES_URL);
            position.setOfflineDate(getMaxOfflineDateStr(chsiRecord.getCreateTime()));
            if (!updateById(position)) {
                log.warn("uploadOldPositions position保存失败 jobId:" + id);
            }

            // 构建ChsiPosition
            ChsiPosition chsiPosition = chsiPositionService.transPosition2ChsiPosition(position);
            chsiPositions.add(chsiPosition);
        }
        if(StrUtil.isNotBlank(report) && report.equals("1")) {
            for (ChsiPosition chsiPosition : chsiPositions) {
                Integer id = Integer.parseInt(chsiPosition.getJobId());
                Future<String> futureAdd = chsiPositionService.addAndAfter(chsiPosition);

                String addInfo = null;
                try {
                    addInfo = futureAdd.get(10, TimeUnit.SECONDS);
                } catch (Exception e) {
                    log.error("上报新增失败 - ChsiServiceImpl - add", e);

                    chsiPositionService.setRecordWait(id + "", "{error:'上报新增重回等待'}", MyChsiConstants.CHSI_RECORD_TYPE_ADD);
                }
                if (addInfo == null) {
                    log.warn("uploadOldPositions Chsi职位上报新增失败 jobId:" + chsiPosition.getJobId() + " addInfo:null");
                    continue;
                }


                if (addInfo.contains("职位已存在")) {
                    String updateInfo = null;
                    Future<String> futureUpdate = chsiPositionService.updateAndAfter(chsiPosition);
                    try {
                        updateInfo = futureUpdate.get(10, TimeUnit.SECONDS);
                    } catch (Exception e) {
                        log.error("上报更新失败 - ChsiServiceImpl - add", e);
                        chsiPositionService.setRecordWait(id + "", "{error:'上报更新重回等待'}", MyChsiConstants.CHSI_RECORD_TYPE_UPDATE);
                    }
                    if (updateInfo == null) {
                        log.warn("uploadOldPositions Chsi职位上报更新失败 jobId:" + chsiPosition.getJobId() + " updateInfo:null");
                    }
                    if (updateInfo.contains("00000000")) {
                        log.info("uploadOldPositions Chsi职位上报更新成功 jobId:" + chsiPosition.getJobId() + " updateInfo:" + updateInfo);
                        successIds.add(id);
                    } else {
                        log.warn("uploadOldPositions Chsi职位上报更新失败 jobId:" + chsiPosition.getJobId() + " updateInfo:" + updateInfo);
                    }

                } else if (addInfo.contains("00000000")) {
                    log.info("uploadOldPositions Chsi职位上报新增成功 jobId:" + chsiPosition.getJobId() + " addInfo:" + addInfo);
                    successIds.add(id);
                } else {
                    log.warn("uploadOldPositions Chsi职位上报新增失败 jobId:" + chsiPosition.getJobId() + " addInfo:" + addInfo);
                }
            }
        }
        return successIds;
    }

    private String getJobTypeFromType(String type){
        String typeFirst2 = type.substring(0,2);
        switch (typeFirst2){
            case "全职":
                return "01";
            case "兼职":
                return "02";
            case "实习":
                return "03";
        }
        throw new ParameterException("type字段不在字典里。");
    }


    private String getDegreeCodeFromDegree(String degree){
        if(degree.contains("博士")){
            return "01";
        }else if(degree.contains("硕士")){
            return "11";
        }else if(degree.contains("本科")){
            return "31";
        }else{
            throw new ParameterException("degree字段不在字典里。");
        }
    }


    private String getAreaCodeFromCompany(Company company){

        String province2 = StrUtil.isBlank(company.getProvince())?"":company.getProvince().substring(0,2);
        String city2 = StrUtil.isBlank(company.getCity())?"":company.getCity().substring(0,2);
        QueryWrapper<ChsiDict> wrapper = new QueryWrapper<ChsiDict>()
                .eq("type","areaCode")
                .like("label","%"+province2+"%"+city2+"%")
                .last("limit 1");
        ChsiDict chsiDict = chsiDictService.getOne(wrapper);
        if(chsiDict == null){
            return "000000";
        }
        else{
            return chsiDict.getValue();
        }

    }


    @Override
    public JsonResult uploadFailed(){


        List<ChsiRecord> chsiRecords = chsiRecordService.list(new QueryWrapper<ChsiRecord>()
                .eq("state",MyChsiConstants.CHSI_RECORD_STATE_FAILED)
                .like("info_return", "职位不存在")
                .orderByDesc("update_time")
        );

        if(CollectionUtil.isEmpty(chsiRecords)){
            return JsonResult.ok("没有需要重新上报的职位");
        }

        List<Integer> ids = chsiRecords.stream().map(item->parseInt(item.getJobId())).collect(Collectors.toList());


        List<Position> positions = baseMapper.selectList(new QueryWrapper<Position>()
                .in("id",ids)
        );

        List<ChsiPosition> chsiPositions = positions.stream().map(chsiPositionService::transPosition2ChsiPosition).collect(Collectors.toList());
        chsiPositionService.addAndAfterList(chsiPositions);

        return JsonResult.ok("已重新上报,需等待一段时间至全部上报完毕。");
    }
}
