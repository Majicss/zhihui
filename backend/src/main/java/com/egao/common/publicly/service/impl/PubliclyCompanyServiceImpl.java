package com.egao.common.publicly.service.impl;

import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.IoUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.egao.common.component.minio.service.MinioService;
import com.egao.common.core.exception.BusinessException;
import com.egao.common.core.utils.ExcelUtils;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.aolan.service.AoLanService;
import com.egao.common.module.company.entity.Company;
import com.egao.common.module.company.entity.vo.CompanyExcelVo;
import com.egao.common.module.company.service.CompanyService;
import com.egao.common.module.company.service.impl.CompanyServiceImpl;
import com.egao.common.module.student.entity.StudentSign;
import com.egao.common.module.student.entity.vo.StudentSignAdminListVO;
import com.egao.common.module.student.mapper.StudentSignBlankMapper;
import com.egao.common.module.student.mapper.StudentSignMapper;
import com.egao.common.module.student.service.*;
import com.egao.common.module.system.service.*;
import com.egao.common.module.validate.service.ValidateRuleService;
import com.egao.common.publicly.mapper.PubliclyCompanyMapper;
import com.egao.common.publicly.service.PubliclyCompanyService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.OutputStream;
import java.util.*;
import java.util.stream.Collectors;

import static cn.hutool.poi.excel.sax.ElementName.row;

/**
 * 单位实现类
 * @author pyx
 */
@Service
@Slf4j
public class PubliclyCompanyServiceImpl extends ServiceImpl<PubliclyCompanyMapper, Company> implements PubliclyCompanyService {

    private final Logger logger = LoggerFactory.getLogger(CompanyServiceImpl.class.getName());

    @Override
    public Company getId(Integer id) {
        return baseMapper.getId(id);
    }

    @Override
    public PageResult<StudentSignAdminListVO> listPage(PageParam<StudentSignAdminListVO> pageParam, Long companyId) {
        return new PageResult<>(
                baseMapper.listPage(pageParam, companyId), // 传递给 Mapper
                pageParam.getTotal()
        );
    }

    @Override
    public void exportExcel(Map<String, Object> page, HttpServletResponse response){
        PageParam<StudentSignAdminListVO> pageParam = new PageParam<>();
        pageParam.setCurrent(1);  // 设置页码
        pageParam.setSize(Integer.MAX_VALUE);  // 设置每页大小
        pageParam.put("companyId", page.get("companyId")); // 设置查询条件

        // 调用方法
        List<StudentSignAdminListVO> list = baseMapper.listPage(pageParam, (Long)page.get("companyId"));

        ExcelWriter writer = ExcelUtil.getWriter(true);

        excelAddHeaderAlias(writer);

        writer.setOnlyAlias(true);

        writer.write(list, true);

        // 设置列自适应宽 必须在write以后
        ExcelUtils.autoColumnMaxSizeAll(writer.getSheet());
        String fileName = "company-pageexport" + DateUtil.format(new Date(), DatePattern.PURE_DATE_PATTERN) + ".xlsx";

        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
        response.setHeader("Content-Disposition","attachment;filename=" + fileName);

        try {
            OutputStream out = response.getOutputStream();
            writer.flush(out, true);
            writer.close();
            IoUtil.close(out);
        } catch (IOException e) {
            writer.close();
            logger.error("导出失败 - PubliclyCompanyServiceImpl - exportExcel", e);
        } finally {
            writer.close();
        }
    }

    private void excelAddHeaderAlias(ExcelWriter writer) {
        writer.addHeaderAlias("yearId", "毕业年份");
        writer.addHeaderAlias("xh", "学号");
        writer.addHeaderAlias("xm", "姓名");
        writer.addHeaderAlias("collegeName", "学院");
        writer.addHeaderAlias("majorName", "专业");
        writer.addHeaderAlias("bjhm", "班级");
        writer.addHeaderAlias("signCategoryLabel", "就业方式");
        writer.addHeaderAlias("signWayLabel", "签约方式");
    }

}
