package com.egao.common.module.system.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * 毕业年份
 * @author lym
 */
@Data
@TableName("sys_year")
public class Year implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键年份 例:2020")
    private Integer id;

    @ApiModelProperty("是否毕业年份 0是 1否")
    private Integer state;

}
