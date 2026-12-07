package com.egao.common.module.recommendation.entity.vo;

import com.egao.common.module.company.entity.Position;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 岗位推荐结果VO
 * 包含推荐信息和匹配详情
 *
 * @author AI Assistant
 */
@Data
@ApiModel(description = "岗位推荐结果")
public class PositionRecommendVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("推荐记录ID")
    private Integer id;

    @ApiModelProperty("职位ID")
    private Integer positionId;

    @ApiModelProperty("企业ID")
    private Integer companyId;

    @ApiModelProperty("企业名称")
    private String companyName;

    @ApiModelProperty("职位名称")
    private String positionName;

    @ApiModelProperty("职位类型（全职、兼职、实习）")
    private String positionType;

    @ApiModelProperty("学历要求")
    private String degree;

    @ApiModelProperty("工作地点")
    private String address;

    @ApiModelProperty("薪资范围")
    private String salary;

    @ApiModelProperty("最低薪资")
    private Integer salaryMin;

    @ApiModelProperty("最高薪资")
    private Integer salaryMax;

    @ApiModelProperty("职位人数")
    private String number;

    @ApiModelProperty("企业性质")
    private String companyNature;

    @ApiModelProperty("企业规模")
    private String companyScale;

    @ApiModelProperty("企业行业")
    private String companyIndustry;

    @ApiModelProperty("企业福利标签")
    private String companyTags;

    @ApiModelProperty("企业网址")
    private String companyWebsite;

    @ApiModelProperty("创建时间")
    private Date createTime;

    @ApiModelProperty("职位详情")
    private String description;

    @ApiModelProperty("是否已读 0=未读 1=已读")
    private String readState;

    @ApiModelProperty("推荐时间")
    private Date recommendTime;

    /* ==================== 匹配度相关字段 ==================== */

    @ApiModelProperty("综合匹配度（0-100）")
    private BigDecimal matchingScore;

    @ApiModelProperty("匹配度百分比字符串")
    private String matchingPercent;

    @ApiModelProperty("职位匹配度")
    private BigDecimal positionMatching;

    @ApiModelProperty("地区匹配度")
    private BigDecimal addressMatching;

    @ApiModelProperty("薪资匹配度")
    private BigDecimal salaryMatching;

    @ApiModelProperty("企业性质匹配度")
    private BigDecimal natureMatching;

    @ApiModelProperty("企业行业匹配度")
    private BigDecimal industryMatching;

    @ApiModelProperty("企业规模匹配度")
    private BigDecimal scaleMatching;

    @ApiModelProperty("学历匹配度")
    private BigDecimal degreeMatching;

    @ApiModelProperty("模型匹配度（0-100，独立推理服务返回；可为空）")
    private BigDecimal modelScore;

    @ApiModelProperty("融合排序分（0-100；未启用模型时通常等于综合匹配度）")
    private BigDecimal finalScore;

    @ApiModelProperty("是否经过模型重排打分")
    private Boolean modelReranked;

    @ApiModelProperty("匹配详情列表")
    private List<MatchingDetail> matchingDetails;

    @ApiModelProperty("匹配标签列表（用于前端展示）")
    private List<String> matchingTags;

    /**
     * 匹配详情内部类
     */
    @Data
    public static class MatchingDetail implements Serializable {
        private static final long serialVersionUID = 1L;

        @ApiModelProperty("匹配维度")
        private String dimension;

        @ApiModelProperty("学生期望值")
        private String studentValue;

        @ApiModelProperty("岗位实际值")
        private String positionValue;

        @ApiModelProperty("该维度匹配度")
        private BigDecimal score;

        @ApiModelProperty("是否匹配")
        private Boolean matched;

        @ApiModelProperty("说明")
        private String description;
    }

    /**
     * 从Position实体转换
     */
    public static PositionRecommendVO fromPosition(Position position) {
        PositionRecommendVO vo = new PositionRecommendVO();
        if (position == null) {
            return vo;
        }
        vo.setPositionId(position.getId());
        vo.setCompanyId(position.getCompanyId());
        vo.setPositionName(position.getName());
        vo.setPositionType(position.getType());
        vo.setDegree(position.getDegree());
        vo.setAddress(position.getAddress());
        vo.setSalary(position.getSalary());
        vo.setSalaryMin(position.getSalaryMin());
        vo.setSalaryMax(position.getSalaryMax());
        vo.setNumber(position.getNumber());
        vo.setDescription(position.getDescription());
        vo.setCompanyNature(position.getProperty());
        vo.setCompanyScale(position.getScale());
        vo.setCompanyIndustry(position.getIndustry());
        vo.setCompanyTags(position.getRecTags());
        vo.setCompanyName(position.getRecName());
        vo.setCompanyWebsite(position.getWebsite());
        vo.setCreateTime(position.getCreateTime());
        return vo;
    }

    /**
     * 计算综合匹配度百分比
     */
    public String getMatchingPercent() {
        if (matchingScore != null) {
            return matchingScore.setScale(0, BigDecimal.ROUND_HALF_UP) + "%";
        }
        return "0%";
    }

    /**
     * 判断是否高质量推荐（匹配度>=80%）
     */
    public boolean isHighQuality() {
        return matchingScore != null && matchingScore.compareTo(new BigDecimal("80")) >= 0;
    }

    /**
     * 判断是否中等推荐（匹配度>=50%）
     */
    public boolean isMediumQuality() {
        return matchingScore != null && matchingScore.compareTo(new BigDecimal("50")) >= 0;
    }
}
