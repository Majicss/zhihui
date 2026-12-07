package com.egao.common.module.student.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 学生毕业去向设置
 * @author lym
 */
@ApiModel(description = "学生毕业去向设置")
@TableName("student_sign_set")
@Data
public class StudentSignSet implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty(value = "邀约失效天数", notes = "邀约后的*天邀约自动拒绝")
    private Integer agreedFailureDay;

    @ApiModelProperty(value = "解约冻结天数", notes = "解约成功后*天不能被邀约、不能应约")
    private Integer terminationFrozenDay;

    @ApiModelProperty(value = "违约金上限限制")
    private Integer penalty;

    @ApiModelProperty(value = "违约金倍数限制", notes = "违约金不超过起薪(转正后)的多少倍")
    private Integer penaltyMultiple;

    @ApiModelProperty(value = "解约次数", notes = "限制应届毕业生解约次数不超过*次。不限制非应届毕业生")
    private Integer termination;

    @ApiModelProperty(value = "奥兰同步开关 0开启 1关闭", notes = "关闭后学院审核通过不在同步到奥兰，如果奥兰没有数据则同步，解约依然删除奥兰")
    private Integer aoLan;

    @ApiModelProperty("基础就业填报 0开启 1关闭")
    private Integer basic;

    @ApiModelProperty("自定义表单验证 0开启 1关闭")
    private Integer validateForm;

    @ApiModelProperty("添加时间")
    private Date createTime;

    @ApiModelProperty("编辑时间")
    private Date updateTime;

    @ApiModelProperty("逻辑删除 0正常 1删除")
    @TableLogic
    private Integer deleted;
}
