package com.egao.common.module.ITdepartment.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * 本科生基本信息表实体类
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("jwxt_xsjbxx_jyxt")
public class JwxtXsjbxxJyxt implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 学号
     */
    @TableId(value = "XH", type = IdType.INPUT)
    private String xh;

    /**
     * 姓名
     */
    @TableField("XM")
    private String xm;

    /**
     * 年级
     */
    @TableField("NJ")
    private String nj;

    /**
     * 预计毕业年份
     */
    @TableField("YJBYNF")
    private String yjbynf;

    /**
     * 性别码
     */
    @TableField("XBM")
    private String xbm;

    /**
     * 性别名称
     */
    @TableField("XBMC")
    private String xbmc;

    /**
     * 专业码
     */
    @TableField("ZYM")
    private String zym;

    /**
     * 专业名称
     */
    @TableField("ZYMC")
    private String zymc;

    /**
     * 学制
     */
    @TableField("XZ")
    private String xz;

    /**
     * 培养方式码
     */
    @TableField("PYFSM")
    private String pyfsm;

    /**
     * 培养方式名称
     */
    @TableField("PYFSMC")
    private String pyfsmc;

    /**
     * 出生日期
     */
    @TableField("CSRQ")
    private String csrq;

    /**
     * 院系所号
     */
    @TableField("YXSH")
    private String yxsh;

    /**
     * 学院名称
     */
    @TableField("XYMC")
    private String xymc;

    /**
     * 班号
     */
    @TableField("BJDM")
    private String bjdm;

    /**
     * 班级名称
     */
    @TableField("BJMC")
    private String bjmc;

    /**
     * 培养层次码
     */
    @TableField("PYCCM")
    private String pyccm;

    /**
     * 培养层次名称
     */
    @TableField("PYCCMC")
    private String pyccmc;

    /**
     * 入学日期
     */
    @TableField("RXRQ")
    private String rxrq;

    /**
     * 身份证件号
     */
    @TableField("SFZJH")
    private String sfzjh;

    /**
     * 考生号
     */
    @TableField("KSH")
    private String ksh;

    /**
     * 学籍状态码
     */
    @TableField("XJZTM")
    private String xjztm;

    /**
     * 学籍状态名称
     */
    @TableField("XJZTMC")
    private String xjztmc;

    /**
     * 学历
     */
    @TableField("XL")
    private String xl;

    /**
     * 学位
     */
    @TableField("XW")
    private String xw;
}