package com.egao.common.module.graduateExam.service;

import com.egao.common.core.web.JsonResult;
import com.egao.common.module.graduateExam.entity.GraduationsIntenSchool;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author ld
 * @since 2025-11-17
 */
public interface IGraduationsIntenSchoolService extends IService<GraduationsIntenSchool> {

    JsonResult importFile(MultipartFile file);

    void exportTemplate(HttpServletResponse response);
}
