package com.egao.common.module.dispatch.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.dispatch.entity.Dispatch;
import com.egao.common.module.system.entity.Dict;
import com.egao.common.module.system.entity.User;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * 派遣信息接口
 * @author pyx
 * @Date 2021/6/25
 */
public interface DispatchService extends IService<Dispatch> {

    /**
     * 分页查询派遣信息
     * @param page 分页参数
     * @return List<Dispatch>
     */
    List<Dispatch> listPage(PageParam<Dispatch> page);

    /**
     * 导入
     * @param file
     * @return
     */
    JsonResult importExcel(MultipartFile file);

    /**
     * 查询所有就业状态
     * @param
     * @return
     */
    List<String> listAllJobStates();

    /**
     * 查询所有就业类别
     * @param
     * @return
     */
    List<String> listAlljobCategories();

}
