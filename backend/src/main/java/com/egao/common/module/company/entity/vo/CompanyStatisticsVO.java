package com.egao.common.module.company.entity.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * @author warmwind
 * @since 2024-09-03 上午10:41
 */
@Data
public class CompanyStatisticsVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("本科毕业生薪资区间3000-5000元")
    private String bkbysSalaryA;
    @ApiModelProperty("本科毕业生薪资区间5001-10000元")
    private String bkbysSalaryB;
    @ApiModelProperty("本科毕业生薪资区间10001-20000元")
    private String bkbysSalaryC;
    @ApiModelProperty("本科毕业生薪资区间20000元以上")
    private String bkbysSalaryD;

    @ApiModelProperty("硕士毕业生薪资区间3000-5000元")
    private String ssbysSalaryA;
    @ApiModelProperty("硕士毕业生薪资区间5001-10000元")
    private String ssbysSalaryB;
    @ApiModelProperty("硕士毕业生薪资区间10001-20000元")
    private String ssbysSalaryC;
    @ApiModelProperty("硕士毕业生薪资区间20000元以上")
    private String ssbysSalaryD;

    @ApiModelProperty("博士毕业生薪资区间3000-5000元")
    private String bsbysSalaryA;
    @ApiModelProperty("博士毕业生薪资区间5001-10000元")
    private String bsbysSalaryB;
    @ApiModelProperty("博士毕业生薪资区间10001-20000元")
    private String bsbysSalaryC;
    @ApiModelProperty("博士毕业生薪资区间20000元以上")
    private String bsbysSalaryD;


}
