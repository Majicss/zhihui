package com.egao.common.publicly;

import com.egao.common.core.web.JsonResult;
import com.egao.common.module.system.entity.College;
import com.egao.common.module.system.entity.Major;
import com.egao.common.module.system.service.CollegeService;
import com.egao.common.module.system.service.MajorService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 控制器
 *
 * @author shu
 */
@Api(tags = "管理")
@RestController
@RequestMapping("${api}")
public class PubliclyController {

    private MajorService majorService;
    private CollegeService collegeService;

    @Autowired
    public PubliclyController(MajorService majorService, CollegeService collegeService) {
        this.majorService = majorService;
        this.collegeService = collegeService;
    }

    @ApiOperation(value = "查询学院")
    @GetMapping("/publicly/colleges")
    public JsonResult colleges() {
        List<College> colleges = collegeService.listAll(null, "");
        return JsonResult.ok().setData(colleges);
    }

    @ApiOperation(value = "查询专业")
    @GetMapping("/publicly/majors")
    public JsonResult majors() {
        List<Major> majors = majorService.listAllNoCode("", null);
        return JsonResult.ok().setData(majors);
    }
}
