package com.egao.common.module.ITdepartment.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * 研究生基本信息表实体类
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("ygb_yjsjbxx_jyxt")
public class YgbYjsjbxxJyxt implements Serializable {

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
     * 班号
     */
    @TableField("BH")
    private String bh;

    /**
     * 年级
     */
    @TableField("NJ")
    private String nj;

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
     * 考生号
     */
    @TableField("KSH")
    private String ksh;

    /**
     * 出生日期
     */
    @TableField("CSRQ")
    private Date csrq;

    /**
     * 学籍状态代码
     */
    @TableField("XJZTDM")
    private String xjztdm;

    /**
     * 学籍状态名称
     */
    @TableField("XJZTMC")
    private String xjztmc;

    /**
     * 院系名称
     */
    @TableField("YXMC")
    private String yxmc;

    /**
     * 院系所号
     */
    @TableField("YXSH")
    private String yxsh;

    /**
     * 培养方式码
     */
    @TableField("PYFSM")
    private String pyfsm;

    /**
     * 证件号码
     */
    @TableField("ZJHM")
    private String zjhm;

    /**
     * 入学年月
     */
    @TableField("RXNY")
    private String rxny;

    /**
     * 预计毕业时间
     */
    @TableField("YJBYSJ")
    private String yjbysj;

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
     * 学制
     */
    @TableField("XZ")
    private String xz;

    /**
     * 学位类型
     */
    @TableField("XWLX")
    private String xwlx;

    /**
     * 学位类型代码
     */
    @TableField("XWLXDM")
    private String xwlxdm;

    /**
     * 学习方式码
     */
    @TableField("XXFSM")
    private String xxfsm;

    /**
     * 学习方式名称
     */
    @TableField("XXFSMC")
    private String xxfsmc;

    /**
     * 学生类别码
     */
    @TableField("XSLBM")
    private String xslbm;

    /**
     * 学生类别名称
     */
    @TableField("XSLBMC")
    private String xslbmc;
}