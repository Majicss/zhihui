package com.egao.common.module.pepesi.entity.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.Date;

@Data
public class PepsiIssuesVO implements Serializable {
    private static final long serialVersionUID = 1L;


    @ApiModelProperty("主键")
    private Integer id;

    @ApiModelProperty("父类id")
    @NotNull(message = "parentid不能为空")
    private Integer parentId;

    @ApiModelProperty("标题")
    @NotBlank(message = "title不能为空")
    private String title;

    @ApiModelProperty("排序")
    @NotNull(message = "sort不能为空")
    private Integer sort;

    @ApiModelProperty("是否需要上传")
    private Integer uploadState;

    @ApiModelProperty("字段是否有效 0无效 1有效")
    private Integer valid;

    @ApiModelProperty("完成人数")
    private Long count;

    @ApiModelProperty("父类标题")
    private String parentTitle;

    @ApiModelProperty("更新时间")
    private Date updateTime;
}
