package com.egao.common.publicly.service;

import com.egao.common.core.web.PageParam;
import com.egao.common.module.cooperative.entity.CooperativeProject;
import com.egao.common.module.cooperative.entity.CooperativeProjectActivity;
import com.egao.common.module.cooperative.entity.CooperativeProjectBanner;
import com.egao.common.module.cooperative.entity.vo.CooperativeProjectActivityListVO;

import java.util.List;

/**
 * 产教融合公开接口
 * @author root
 */
public interface PubliclyCooperativeProjectService {

    /**
     * 查询所有公开banner
     * @return
     */
    List<CooperativeProjectBanner> listAllBanner();

}
