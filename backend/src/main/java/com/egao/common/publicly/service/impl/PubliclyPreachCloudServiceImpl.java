package com.egao.common.publicly.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.company.constants.AttachmentConstants;
import com.egao.common.module.company.entity.Attachment;
import com.egao.common.module.company.entity.Position;
import com.egao.common.module.company.entity.PreachCloud;
import com.egao.common.module.company.service.AttachmentService;
import com.egao.common.module.company.service.PositionService;
import com.egao.common.module.system.entity.College;
import com.egao.common.module.system.service.CollegeService;
import com.egao.common.publicly.entity.PubliclyCareerVO;
import com.egao.common.publicly.mapper.PubliclyPreachCloudMapper;
import com.egao.common.publicly.service.PubliclyPreachCloudService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * 空中宣讲会接口实现类
 *
 * @author pyx
 */
@Service
public class PubliclyPreachCloudServiceImpl extends ServiceImpl<PubliclyPreachCloudMapper, PreachCloud> implements PubliclyPreachCloudService {
    @Autowired
    private AttachmentService attachmentService;
    @Autowired
    private PositionService positionService;
    @Autowired
    private CollegeService collegeMajorService;

    @Override
    public List<PubliclyCareerVO> listPage(PageParam<PubliclyCareerVO> pageParam) {
        return baseMapper.listPage(pageParam);
    }

    @Override
    public PreachCloud getId(Integer id) {
        QueryWrapper<PreachCloud> preachCloudQueryWrapper = new QueryWrapper<>();
        preachCloudQueryWrapper.eq("state", "1").eq("invalid", 0).isNotNull("hold_time").eq("id", id);
        PreachCloud preachCloud = baseMapper.selectOne(preachCloudQueryWrapper);

        if (preachCloud == null) {
            return new PreachCloud();
        }

        //插入附件集合
        List<Attachment> attachmentList = attachmentService.getAttachByBusinessId(preachCloud.getId(), AttachmentConstants.TYPE_PREACH_CLOUD);
        if (attachmentList.size() == 0) {
            preachCloud.setAttachmentList(null);
        } else {
            preachCloud.setAttachmentList(attachmentList);
        }

        //更新点击量
        if (preachCloud.getHits() == null) {
            preachCloud.setHits(0);
        }
        preachCloud.setHits(preachCloud.getHits() + 1);
        baseMapper.updateById(preachCloud);

        if (!StrUtil.isBlank(preachCloud.getPositionIds())) {
            List<Position> listPosition = positionService.getPositionByIds(preachCloud.getPositionIds());

            for (Position position : listPosition) {
                if (!StrUtil.isBlank(position.getMajor())) {
                    String[] majors = position.getMajor().split(",");
                    ArrayList<String> majorNameList = new ArrayList<>();

                    for (String majorId : majors) {
                        College major = collegeMajorService.getByCode(majorId);

                        if (major != null) {
                            majorNameList.add(major.getName());
                        }
                    }

                    position.setMajorName(StringUtils.join(majorNameList, ","));
                }
            }

            if (listPosition.size() == 0) {
                preachCloud.setListPosition(null);
            } else {
                preachCloud.setListPosition(listPosition);
            }

        }

        return preachCloud;
    }

    @Override
    public Integer allHists(HashMap<String, String> createTimeMap) {
        return baseMapper.allHists(createTimeMap);
    }
}
