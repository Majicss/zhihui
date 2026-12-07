package com.egao.common.module.recommendation.support;

import cn.hutool.core.util.StrUtil;
import com.egao.common.module.company.entity.Company;
import com.egao.common.module.company.entity.Position;
import com.egao.common.module.recommendation.entity.StudentWillingness;
import com.egao.common.module.student.entity.Student;

/**
 * 将业务字段拼接为与训练数据相近的自由文本，供匹配模型编码。
 */
public final class JobMatchTextBuilder {

    private JobMatchTextBuilder() {
    }

    public static String buildStudentText(Student student, StudentWillingness w) {
        StringBuilder sb = new StringBuilder();
        if (student != null) {
            appendLine(sb, "姓名", student.getXm());
            appendLine(sb, "学历", student.getXl());
            appendLine(sb, "学院", student.getCollegeName());
            appendLine(sb, "专业", student.getMajorName());
            appendLine(sb, "年级", student.getGrade());
        }
        if (w != null) {
            appendLine(sb, "期望职位", w.getIntenNames());
            appendLine(sb, "期望工作地区", w.getIntenAddresses());
            if (w.getIntenSalaryMin() != null || w.getIntenSalaryMax() != null) {
                String range = formatSalaryRange(w.getIntenSalaryMin(), w.getIntenSalaryMax());
                appendLine(sb, "期望月薪", range);
            }
            appendLine(sb, "期望单位性质", w.getIntenNatures());
            appendLine(sb, "期望单位行业", w.getIntenIndustries());
            appendLine(sb, "期望单位规模", w.getIntenScales());
        }
        return compact(sb.toString());
    }

    public static String buildJobText(Position p, Company company) {
        if (p == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        appendLine(sb, "职位名称", p.getName());
        appendLine(sb, "职位标题", p.getJobTitle());
        appendLine(sb, "职位类型", p.getType());
        appendLine(sb, "学历要求", p.getDegree());
        appendLine(sb, "工作地点", p.getAddress());
        appendLine(sb, "薪资", p.getSalary());
        appendLine(sb, "对标专业", p.getMajor());
        appendLine(sb, "岗位职责", p.getDuty());
        appendLine(sb, "职位详情", p.getDescription());
        appendLine(sb, "招聘单位", StrUtil.isNotBlank(p.getRecName()) ? p.getRecName()
                : (company != null ? company.getName() : null));
        appendLine(sb, "单位性质", StrUtil.isNotBlank(p.getProperty())
                ? p.getProperty() : (company != null ? company.getNature() : null));
        appendLine(sb, "所属行业", StrUtil.isNotBlank(p.getIndustry())
                ? p.getIndustry() : (company != null ? company.getIndustry() : null));
        appendLine(sb, "单位规模", StrUtil.isNotBlank(p.getScale())
                ? p.getScale() : (company != null ? company.getScale() : null));
        appendLine(sb, "福利标签", p.getRecTags());
        return compact(sb.toString());
    }

    private static void appendLine(StringBuilder sb, String label, String value) {
        if (StrUtil.isBlank(value)) {
            return;
        }
        sb.append(label).append("：").append(value.trim()).append(" ");
    }

    private static String compact(String s) {
        return StrUtil.trim(s).replaceAll("\\s+", " ");
    }

    private static String formatSalaryRange(Integer min, Integer max) {
        if (min != null && max != null) {
            return min + "-" + max;
        }
        if (min != null) {
            return min + "以上";
        }
        if (max != null) {
            return max + "以下";
        }
        return "";
    }
}
