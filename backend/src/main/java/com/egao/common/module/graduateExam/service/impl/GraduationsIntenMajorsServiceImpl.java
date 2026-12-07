package com.egao.common.module.graduateExam.service.impl;

import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.IoUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.egao.common.core.exception.ParameterException;
import com.egao.common.core.utils.CoreUtil;
import com.egao.common.core.utils.ExcelUtils;
import com.egao.common.core.web.JsonResult;
import com.egao.common.module.graduateExam.entity.GraduationsIntenMajors;
import com.egao.common.module.graduateExam.entity.GraduationsIntenSchool;
import com.egao.common.module.graduateExam.mapper.GraduationsIntenMajorsMapper;
import com.egao.common.module.graduateExam.service.IGraduationsIntenMajorsService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.OutputStream;
import java.util.*;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author ld
 * @since 2025-11-16
 */
@Service
public class GraduationsIntenMajorsServiceImpl extends ServiceImpl<GraduationsIntenMajorsMapper, GraduationsIntenMajors> implements IGraduationsIntenMajorsService {

    private final Logger logger = LoggerFactory.getLogger(GraduationsIntenMajorsServiceImpl.class.getName());
    @Override
    public JsonResult importFile(MultipartFile file) {
        StringBuilder sb = new StringBuilder();
        try {
            // 读取Excel
            int startRow = 1;
            ExcelReader reader = ExcelUtil.getReader(file.getInputStream(), 0);
            List<List<Object>> list = reader.read(startRow);

            // 进行非空和重复检查
            sb.append(CoreUtil.excelCheckBlank(list, startRow, 0));
            sb.append(CoreUtil.excelCheckRepeat(list, startRow, 0));
            if (!sb.toString().isEmpty()) {
                return JsonResult.error(sb.toString());
            }

            List<GraduationsIntenMajors> intenMajorsList = new ArrayList<>();
            for (int i = 0; i < list.size(); i++) {
                List<Object> objects = list.get(i);
                String majorCode = String.valueOf(objects.get(0));
                String majorName = String.valueOf(objects.get(1));
                String majorCategoryName = String.valueOf(objects.get(2));
                String subjectName = String.valueOf(objects.get(3));
                String year = String.valueOf(objects.get(4));
                Integer yearId = Integer.parseInt(year);

                QueryWrapper<GraduationsIntenMajors> wrapper = new QueryWrapper<>();
                wrapper.eq("major_code", majorCode);
                wrapper.eq("year_id", yearId);
                GraduationsIntenMajors tem = baseMapper.selectOne(wrapper);
                if (tem != null) {
                    sb.append("第");
                    sb.append(i + startRow + 1);
                    sb.append("行第1");
                    sb.append("列专业已存在，请勿重复添加;\r\n");
                }else {
                    GraduationsIntenMajors intenMajor = new GraduationsIntenMajors();
                    intenMajor.setMajorCode(majorCode);
                    intenMajor.setMajorName(majorName);
                    intenMajor.setMajorCategoryName(majorCategoryName);
                    intenMajor.setSubjectName(subjectName);
                    intenMajor.setYearId(yearId);
                    intenMajorsList.add(intenMajor);
                }
            }

            if (!sb.toString().isEmpty()) {
                return JsonResult.error(sb.toString());
            }

            int okNum = 0, errorNum = 0;
            for (GraduationsIntenMajors intenMajor : intenMajorsList) {
                int i = baseMapper.insert(intenMajor);
                if (i > 0) {
                    okNum++;
                } else {
                    errorNum++;
                }
            }
            return JsonResult.ok("导入完成，成功" + okNum + "条，失败" + errorNum + "条");
        } catch (IOException e) {
            e.printStackTrace();
        }

        return JsonResult.error("导入失败");
    }

    @Override
    public void exportTemplate(HttpServletResponse response) {
        // 导出excel模板
        ExcelWriter writer = ExcelUtil.getWriter(true);

        List<String> headers = Arrays.asList("专业代码", "专业名称", "专业大类名称", "学科名称", "导入年份");
        writer.writeHeadRow(headers);

        // 设置列宽
        if (writer.getSheet() != null) {
            ExcelUtils.autoColumnMaxSizeAll(writer.getSheet());
        }

        String fileName = "graduates-itenMajors-" + DateUtil.format(new Date(), DatePattern.PURE_DATE_PATTERN) + ".xlsx";

        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
        response.setHeader("Content-Disposition", "attachment;filename=" + fileName);

        try {
            OutputStream out = response.getOutputStream();
            writer.flush(out, true);
            writer.close();
            IoUtil.close(out);
        } catch (IOException e) {
            writer.close();
            logger.error("导出失败 - StudentSignServiceImpl - exportStudentSign", e);
        } finally {
            writer.close();
        }

    }

}
