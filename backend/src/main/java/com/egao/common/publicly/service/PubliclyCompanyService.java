package com.egao.common.publicly.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.company.entity.Company;
import com.egao.common.module.student.entity.vo.StudentSignAdminListVO;

import javax.servlet.http.HttpServletResponse;
import java.util.Map;

/**
 * 单位接口
 * @author pyx
 */
public interface PubliclyCompanyService extends IService<Company> {
    /**
     * 根据id查询单位详情
     * @param id
     * @return
     */
    Company getId(Integer id);

    /**
     * 分页查询企业招聘情况
     * @param pageParam PageParam<StudentSignAdminListVO>
     * @return PageResult<StudentSignAdminListVO>
     */
    PageResult<StudentSignAdminListVO> listPage(PageParam<StudentSignAdminListVO> pageParam, Long companyId);

    /**
     * 导出excel
     * @param page 请求参数（不含分页参数）
     * @param response response 响应下载excel
     */
    void exportExcel(Map<String, Object> page, HttpServletResponse response);
}
