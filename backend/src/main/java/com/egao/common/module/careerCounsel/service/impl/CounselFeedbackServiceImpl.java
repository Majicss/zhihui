package com.egao.common.module.careerCounsel.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.egao.common.core.exception.ParameterException;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.careerCounsel.constants.CareerCounselConstants;
import com.egao.common.module.careerCounsel.entity.CounselFeedback;
import com.egao.common.module.careerCounsel.entity.CounselRecord;
import com.egao.common.module.careerCounsel.mapper.CounselFeedbackMapper;
import com.egao.common.module.careerCounsel.mapper.CounselRecordMapper;
import com.egao.common.module.careerCounsel.service.ICounselFeedbackService;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.session.SqlSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.Date;


/**
 *  服务实现类
 *
 * @author ly
 */
@Service
public class CounselFeedbackServiceImpl extends ServiceImpl<CounselFeedbackMapper, CounselFeedback> implements ICounselFeedbackService {

    @Autowired
    private CounselFeedbackMapper baseMapper;
    private final CounselRecordMapper counselRecordMapper;

    public CounselFeedbackServiceImpl(CounselRecordMapper counselRecordMapper) {
        this.counselRecordMapper = counselRecordMapper;
    }

    @Transactional
    @Override
    public JsonResult add(CounselFeedback counselFeedback) {
        if (counselFeedback == null){
            throw new ParameterException("参数对象为空");
        }

        //状态限制，看是否为完成咨询
        CounselRecord counselRecord = counselRecordMapper.selectById(counselFeedback.getCounselRecordId());
        if(counselRecord.getStatus() == CareerCounselConstants.COUNSEL_STATUS_FEEDBACK){
            return JsonResult.error("已完成评价，不可重复评价！");
        }
        if(counselRecord.getStatus() != CareerCounselConstants.COUNSEL_STATUS_FINISH){
            return JsonResult.error("请完成咨询后，再进行评价。谢谢！");
        }

        // 添加评价记录
        baseMapper.insert(counselFeedback);

        // 修改咨询记录信息状态
        counselRecord.setStatus(CareerCounselConstants.COUNSEL_STATUS_FEEDBACK);
        counselRecord.setUpdateTime(new Date());
        counselRecordMapper.updateById(counselRecord);

        return JsonResult.ok("已完成评价");
    }

    @Override
    public JsonResult read(Integer counselRecordId) {
        if (counselRecordId == null) {
            throw new ParameterException("参数counselRecordId为空");
        }

        LambdaQueryWrapper<CounselFeedback> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(CounselFeedback::getCounselRecordId, counselRecordId);

        CounselFeedback counselFeedback = baseMapper.selectOne(queryWrapper);
        return JsonResult.ok().setData(counselFeedback);
    }


    @Override
    public JsonResult delete(Integer[] counselRecordIds) {
        if (counselRecordIds == null || counselRecordIds.length == 0) {
            throw new ParameterException("参数counselRecordIds为空");
        }

        LambdaQueryWrapper<CounselFeedback> deleteWrapper = new LambdaQueryWrapper<>();
        deleteWrapper.in(CounselFeedback::getCounselRecordId, Arrays.asList(counselRecordIds));

        int deletedCount = baseMapper.delete(deleteWrapper);

        if (deletedCount > 0) {
            return JsonResult.ok("删除成功");
        } else {
            return JsonResult.error("删除失败，未找到匹配的记录");
        }
    }

}