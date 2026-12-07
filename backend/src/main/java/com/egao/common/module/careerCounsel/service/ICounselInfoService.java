package com.egao.common.module.careerCounsel.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.careerCounsel.entity.CounselInfo;
import org.springframework.web.multipart.MultipartFile;


/**
 *  服务接口
 * @author ly
 */
public interface ICounselInfoService extends IService<CounselInfo> {

    /**
     * 就业中心和学院咨询可预约信息展示
     * @param date
     * @param collegeCode
     */
    JsonResult readCounsel(String date, String collegeCode);

    /**
     * 查询列表
     * @param page
     * @return PageResult<CounselInfo>
     */
    PageResult<CounselInfo> list(PageParam<CounselInfo> page);

    /**
     * 根据id查询单个信息
     * @param id id
     * @return JsonResult
     */
    JsonResult read(Integer id);

    /**
     * 教师取消
     * @param id id
     * @return JsonResult
     */
    JsonResult cancel(Integer id);

    /**
     * 添加
     * @param model 信息
     * @return JsonResult
     */
    JsonResult add(CounselInfo model);

    /**
     * 修改信息
     * @param model 信息
     * @return JsonResult
     */
    JsonResult update(CounselInfo model);

    /**
     * 根据ids删除
     * @param ids ids
     * @return JsonResult
     */
    JsonResult delete(Integer[] ids);

    /**
     * 导入excel
     * @param file excel
     * @return
     */
    JsonResult importExcel(MultipartFile file);

}