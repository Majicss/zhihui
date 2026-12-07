package com.egao.common.module.pepesi.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.pepesi.entity.PepsiIssues;
import com.egao.common.module.pepesi.entity.vo.PepsiIssuesVO;

import java.util.List;
import java.util.Map;

/**
 * @author pyx
 */
public interface PepsiIssuesService extends IService<PepsiIssues> {
    /**
     * 查询百事所有事项
     * @return List<PepsiIssues>
     */
    List<PepsiIssues> listAll();


    /**
     * 分页查询100件事实体类
     */
    List<PepsiIssuesVO> listPage(PageParam<PepsiIssues> pageParam);

    /**
     * 添加100件事实体类
     *  * @param pepsiIssues 包含新事情信息的实体对象
     *  * @return JsonResult 操作结果（成功/失败信息+数据）
     */

    JsonResult addIssue(PepsiIssuesVO pepsiIssuesVO);

    /**
     * 修改100件事实体类
     */

    JsonResult updateIssue(PepsiIssuesVO pepsiIssuesVO);

    /**
     * 删除100件事实体类
     */

    JsonResult setValidIssue(Integer id);



    PepsiIssues getParentIssues(Integer id, List<PepsiIssues> pepsiIssuesList);
}
