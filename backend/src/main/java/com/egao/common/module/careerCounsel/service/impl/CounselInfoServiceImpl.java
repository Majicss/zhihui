package com.egao.common.module.careerCounsel.service.impl;


import cn.hutool.core.util.StrUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.egao.common.core.exception.ParameterException;
import com.egao.common.core.utils.CoreUtil;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.careerCounsel.constants.CareerCounselConstants;
import com.egao.common.module.careerCounsel.entity.CounselInfo;
import com.egao.common.module.careerCounsel.entity.CounselRecord;
import com.egao.common.module.careerCounsel.mapper.CounselInfoMapper;
import com.egao.common.module.careerCounsel.mapper.CounselRecordMapper;
import com.egao.common.module.careerCounsel.service.ICounselInfoService;
import com.egao.common.module.careerCounsel.service.ICounselRecordService;
import com.egao.common.module.system.entity.User;
import com.egao.common.module.workLog.entity.WorkLogItem;
import com.egao.common.module.workLog.entity.vo.WorkLogItemVO;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;


/**
 *  服务实现类
 *
 * @author ly
 */
@Service
public class CounselInfoServiceImpl extends ServiceImpl<CounselInfoMapper, CounselInfo> implements ICounselInfoService {

    private final CounselInfoMapper counselInfoMapper;

    @Autowired
    private CounselInfoMapper baseMapper;

    @Autowired
    private CounselRecordMapper counselRecordMapper;

    public CounselInfoServiceImpl(CounselInfoMapper counselInfoMapper) {
        this.counselInfoMapper = counselInfoMapper;
    }

    @Override
    public JsonResult readCounsel(String date, String collegeCode) {
        if (StrUtil.isBlank(date)) {
            throw new ParameterException("参数对象为空");
        }
        LocalDate inputDate = LocalDate.parse(date);
        LocalDate beginDate = inputDate.with(DayOfWeek.MONDAY);
        LocalDate endDate = inputDate.with(DayOfWeek.SUNDAY).plusDays(1);
        QueryWrapper<CounselInfo> wrapper = new QueryWrapper<>();
        wrapper.ne("deleted", 1);
        wrapper.ne("status", CareerCounselConstants.COUNSEL_STATUS_CANCEL);
        wrapper.eq(collegeCode !=null,"college_code", collegeCode);
        wrapper.ge(beginDate != null, "counsel_date", beginDate);
        wrapper.lt(endDate != null, "counsel_date", endDate);
        wrapper.orderByDesc("counsel_date");
        List<CounselInfo> counsels = counselInfoMapper.selectList(wrapper);

        for (CounselInfo counsel : counsels) {
            if (counsel.getCounselDate() != null) {
                // 将 java.util.Date 转换为 java.time.LocalDate
                LocalDate localDate = counsel.getCounselDate().toInstant()
                        .atZone(ZoneId.systemDefault())
                        .toLocalDate();
                DayOfWeek dayOfWeek = localDate.getDayOfWeek();
                String weekDay = getWeekday(dayOfWeek); // 调用转换方法
                counsel.setCounselWeek(weekDay);
            }
        }

        return JsonResult.ok().setData(counsels);
    }

    private String getWeekday(DayOfWeek dayOfWeek) {
        switch (dayOfWeek) {
            case MONDAY: return "星期一";
            case TUESDAY: return "星期二";
            case WEDNESDAY: return "星期三";
            case THURSDAY: return "星期四";
            case FRIDAY: return "星期五";
            case SATURDAY: return "星期六";
            case SUNDAY: return "星期日";
            default: return null;
        }
}

    @Override
    public PageResult<CounselInfo> list(PageParam<CounselInfo> page) {
        QueryWrapper<CounselInfo> wrapper = new QueryWrapper<>();
        if (page.getPageData().get("counselType") != null) {
            wrapper.eq("counsel_type", page.getPageData().get("counselType"));
        }
        if (page.getPageData().get("teacherName") != null) {
            wrapper.eq("teacher_name", page.getPageData().get("teacherName"));
        }
        if (page.getPageData().get("beginDate") != null) {
            wrapper.ge("counsel_date", page.getPageData().get("beginDate"));
        }
        if (page.getPageData().get("endDate") != null) {
            wrapper.le("counsel_date", page.getPageData().get("endDate"));
        }
        if (page.getPageData().get("counselDate") != null) {
            wrapper.le("counsel_date", page.getPageData().get("counselDate"));
        }
        if (page.getPageData().get("counselPlace") != null) {
            wrapper.eq("counsel_place", page.getPageData().get("counselPlace"));
        }
        if (page.getPageData().get("counselTime") != null) {
            wrapper.eq("counsel_time", page.getPageData().get("counselTime"));
        }
        if (page.getPageData().get("status") != null) {
            wrapper.eq("status", page.getPageData().get("status"));
        }

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();
        wrapper.eq("college_code", user.getCollegeCode() );

        wrapper.select("id",  "counsel_type", "teacher_name","count",
                "counsel_date", "counsel_time", "counsel_place", "status",
                "create_time", "update_time", "deleted");
        wrapper.orderByDesc("counsel_date").orderByDesc("id");
        return new PageResult<>(this.page(page,wrapper).getRecords(), page.getTotal());
    }

    @Override
    @Transactional
    public JsonResult add(CounselInfo counselInfo) {
        if (counselInfo ==null){
            throw new ParameterException("参数对象为空");
        }

        if (StringUtils.isBlank(counselInfo.getCounselType())) {
            throw new ParameterException("咨询类型不能为空");
        }
        if (StringUtils.isBlank(counselInfo.getCounselPlace())) {
            throw new ParameterException("咨询地点不能为空");
        }
        if (StringUtils.isBlank(counselInfo.getTeacherName())) {
            throw new ParameterException("咨询师不能为空");
        }
        if (counselInfo.getCounselDate() == null) {
            throw new ParameterException("咨询日期不能为空");
        } else if (counselInfo.getCounselDate().before(new Date())) {
            throw new ParameterException("咨询日期不能早于当前日期");
        }
        if (StringUtils.isBlank(counselInfo.getCounselTime())) {
            throw new ParameterException("咨询时间不能为空");
        }
        if (counselInfo.getCount() == null || counselInfo.getCount() <= 0) {
            throw new ParameterException("容纳人数必须大于0");
        }

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();

        counselInfo.setCollegeCode(user.getCollegeCode() == null ? "" : user.getCollegeCode());
        counselInfo.setStatus(CareerCounselConstants.COUNSEL_STATUS_INIT); // 默认初始状态
        counselInfo.setSurplusCount(counselInfo.getCount()); // 剩余可预约数=容纳人数
        counselInfo.setCreateBy(user.getUserId());
        counselInfo.setCreateTime(new Date());
        counselInfo.setUpdateBy(user.getUserId());
        counselInfo.setUpdateTime(new Date());


        int conflictCount = baseMapper.selectCount(new QueryWrapper<CounselInfo>()
                .eq("teacher_name", counselInfo.getTeacherName())
                .eq("counsel_date", counselInfo.getCounselDate())
                .eq("counsel_time", counselInfo.getCounselTime())
        );
        if (conflictCount > 0) {
            throw new ParameterException("该咨询师在此时间段已有其他咨询安排");
        }

        if (baseMapper.insert(counselInfo) <= 0) {
            throw new RuntimeException("添加咨询失败");
        }
        return JsonResult.ok("添加成功");
    }

    @Override
    public JsonResult read(Integer id) {
        if (id == null) {
            throw new ParameterException("参数对象为空");
        }

        CounselInfo counselInfo = baseMapper.selectById(id);
        return JsonResult.ok().setData(counselInfo);
    }

    @Override
    public JsonResult cancel(Integer id) {
        if (id == null) {
            throw new ParameterException("咨询ID不能为空");
        }

        CounselInfo model = baseMapper.selectById(id);
        if (model == null) {
            throw new ParameterException("未找到咨询信息");
        }

        if (new Date().after(model.getCounselDate())) {
            throw new ParameterException("咨询日期已过，不允许取消");
        }

        if (model.getStatus() != CareerCounselConstants.COUNSEL_STATUS_INIT) {
            throw new ParameterException("当前状态不允许取消");
        }
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();

        model.setStatus(CareerCounselConstants.COUNSEL_STATUS_CANCEL);
        model.setUpdateTime(new Date());
        model.setUpdateBy(user.getUserId());
        if (baseMapper.updateById(model) <= 0) {
            throw new RuntimeException("取消咨询失败");
        }

        UpdateWrapper<CounselRecord> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("counsel_info_id", id);
        CounselRecord counselRecord = new CounselRecord();
        counselRecord.setStatus(CareerCounselConstants.COUNSEL_STATUS_CANCEL);
        int updateResult = counselRecordMapper.update(counselRecord, updateWrapper);
        if (updateResult < 0) {
            throw new RuntimeException("更新咨询记录失败");
        }

        return JsonResult.ok("取消成功");
    }

    @Override
    public JsonResult update(CounselInfo counselInfo) {
        if (counselInfo == null) {
            throw new ParameterException("参数对象为空");
        }

        if (counselInfo.getId() == null) {
            throw new ParameterException("咨询ID不能为空");
        }

        CounselInfo model = baseMapper.selectById(counselInfo.getId());
        if (model == null) {
            throw new ParameterException("未找到咨询信息");
        }

        if (new Date().after(model.getCounselDate())) {
            throw new ParameterException("咨询日期已过，不允许修改");
        }

        if (model.getStatus() != CareerCounselConstants.COUNSEL_STATUS_INIT) {
            throw new ParameterException("当前状态不允许修改");
        }

        Date newCounselDate = counselInfo.getCounselDate();
        if (newCounselDate != null && new Date().after(newCounselDate)) {
            throw new ParameterException("新的咨询日期已过，不允许修改");
        }
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();

        model.setCounselType(counselInfo.getCounselType());
        model.setTeacherName(counselInfo.getTeacherName());
        model.setCounselPlace(counselInfo.getCounselPlace());
        model.setCounselDate(counselInfo.getCounselDate());
        model.setCounselTime(counselInfo.getCounselTime());
        model.setCount(counselInfo.getCount());
        model.setUpdateTime(new Date());
        model.setUpdateBy(user.getUserId());

        if (baseMapper.updateById(model) <= 0) {
            throw new RuntimeException("更新咨询信息失败");
        }

        return JsonResult.ok("修改成功");
    }

    @Override
    public JsonResult delete(Integer[] ids) {
        if (ids == null) {
            throw new ParameterException("参数对象为空");
        }

        if (ids != null || ids.length > 0) {
            baseMapper.deleteBatchIds(Arrays.asList(ids));
        }
        return JsonResult.ok("删除成功");
    }

    //    导入
    @Override
    public JsonResult importExcel(MultipartFile file) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();

        StringBuilder sb = new StringBuilder();
        try {
            if (file == null || file.isEmpty()) {
                return JsonResult.error("未上传文件或文件为空");
            }

            // 读取Excel
            int startRow = 1;
            ExcelReader reader = ExcelUtil.getReader(file.getInputStream(), 0);
            List<List<Object>> list = reader.read(startRow);
            if (list == null || list.isEmpty()) {
                return JsonResult.error("Excel 数据为空");
            }

            // 进行非空和重复检查
            sb.append(CoreUtil.excelCheckBlank(list, startRow, 0));
            sb.append(CoreUtil.excelCheckRepeat(list, startRow, 0));
            if (!sb.toString().isEmpty()) {
                return JsonResult.error(sb.toString());
            }

            // 进行数据库层面检查
            List<CounselInfo> counselInfoList = new ArrayList<>();
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            for (int i = 0; i < list.size(); i++) {
                List<Object> objects = list.get(i);
                try {
                    CounselInfo counselinfo = new CounselInfo();
                    // 设置基本字段
                    counselinfo.setCounselType(String.valueOf(objects.get(1))); // 咨询类型
                    counselinfo.setTeacherName(String.valueOf(objects.get(2))); // 教师姓名
                    counselinfo.setCount(Integer.parseInt(String.valueOf(objects.get(3)))); // 可预约总数
                    counselinfo.setSurplusCount(Integer.parseInt(String.valueOf(objects.get(4)))); // 剩余可预约数
                    counselinfo.setCounselDate(dateFormat.parse(String.valueOf(objects.get(5)))); // 咨询日期
                    counselinfo.setCounselTime(String.valueOf(objects.get(6))); // 咨询时间段
                    counselinfo.setCounselPlace(String.valueOf(objects.get(7))); // 咨询地点

                    // 设置系统字段
                    counselinfo.setStatus(CareerCounselConstants.COUNSEL_STATUS_INIT); // 默认设置为"待审核"状态
                    counselinfo.setCreateTime(new Date());
                    counselinfo.setCreateBy(user.getUserId());
                    counselinfo.setUpdateTime(new Date());
                    counselinfo.setUpdateBy(user.getUserId());

                    // 检查是否已存在相同记录
                    int existCount = baseMapper.selectCount(new QueryWrapper<CounselInfo>()
                            .eq("counsel_type", counselinfo.getCounselType())
                            .eq("teacher_name", counselinfo.getTeacherName())
                            .eq("counsel_date", counselinfo.getCounselDate())
                            .eq("counsel_time", counselinfo.getCounselTime())
                            .eq("counsel_place", counselinfo.getCounselPlace())
                    );

                    if (existCount == 0) {
                        counselInfoList.add(counselinfo);
                    } else {
                        sb.append("第").append(i + startRow + 1).append("行数据已存在;\r\n");
                    }
                } catch (Exception e) {
                    sb.append("第").append(i + startRow + 1).append("行数据格式错误;");
                    if (e instanceof ParseException) {
                        sb.append("日期格式应为yyyy-MM-dd;");
                    } else if (e instanceof NumberFormatException) {
                        sb.append("数量必须为整数;");
                    }
                    sb.append("\r\n");
                }
            }

            if (!sb.toString().isEmpty()) {
                return JsonResult.error(sb.toString());
            }

            int okNum = 0, errorNum = 0;
            for (CounselInfo counselInfo : counselInfoList) {
                if (baseMapper.insert(counselInfo) > 0) {
                    okNum++;
                } else {
                    errorNum++;
                }
            }
            return JsonResult.ok("导入完成，成功" + okNum + "条，失败" + errorNum + "条");
        } catch (IOException e) {
            e.printStackTrace();
        }

        return JsonResult.error("导入失败");
    }

}