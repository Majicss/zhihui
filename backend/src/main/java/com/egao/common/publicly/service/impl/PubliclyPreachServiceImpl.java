package com.egao.common.publicly.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.company.constants.AttachmentConstants;
import com.egao.common.module.company.entity.Attachment;
import com.egao.common.module.company.entity.Position;
import com.egao.common.module.company.entity.Preach;
import com.egao.common.module.company.service.AttachmentService;
import com.egao.common.module.company.service.PositionService;
import com.egao.common.module.system.entity.College;
import com.egao.common.module.system.service.CollegeService;
import com.egao.common.publicly.entity.PubliclyCareerVO;
import com.egao.common.publicly.mapper.PubliclyPreachMapper;
import com.egao.common.publicly.service.PubliclyPreachService;
import com.egao.common.publicly.utils.CalendarUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * 首页校内宣讲会接口实现类
 *
 * @author pyx
 */
@Service
public class PubliclyPreachServiceImpl extends ServiceImpl<PubliclyPreachMapper, Preach> implements PubliclyPreachService {
    @Autowired
    private PositionService positionService;
    @Autowired
    private CollegeService collegeMajorService;
    @Autowired
    private AttachmentService attachmentService;

    @Override
    public List<PubliclyCareerVO> listPage(PageParam<PubliclyCareerVO> pageParam) {
        CalendarUtils.putTime(pageParam);
        return baseMapper.listPage(pageParam);
    }

    @Override
    public Preach getId(Integer id) {
        Preach preach = baseMapper.getId(id);

        if (preach == null) {
            return new Preach();
        }

        //插入附件集合
        List<Attachment> attachmentList = attachmentService.getAttachByBusinessId(preach.getId(), AttachmentConstants.TYPE_PREACH);
        preach.setAttachmentList(attachmentList);

        preach.setHits(preach.getHits() == null ? 0 : preach.getHits() + 1);
        baseMapper.updateById(preach);

        // 查询职位信息
        if (!StrUtil.isBlank(preach.getPositionIds())) {
            List<Position> listPosition = positionService.getPositionByIds(preach.getPositionIds());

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
                preach.setListPosition(null);
            } else {
                preach.setListPosition(listPosition);
            }

        }

        return preach;
    }

    @Override
    public Integer allHists(HashMap<String, String> createTimeMap) {
        return baseMapper.allHists(createTimeMap);
    }
}
