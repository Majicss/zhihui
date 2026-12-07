package com.egao.common.module.validate.controller;

import com.egao.common.core.web.BaseController;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * 验证字段控制器
 *
 * @author warmwind
 * @since 2024-11-21 14:04:53
 */
@Api(tags = "验证字段管理")
@RestController
@RequestMapping("/api/validate/validate-field")
public class ValidateFieldController extends BaseController {


}
