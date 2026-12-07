package com.egao.common.module.system.constants;

/**
 * 学院专业常量工具类
 * @author lym
 */
public class CollegeMajorConstants {

    /** 学院 */
    public static final int TYPE_COLLEGE = 1;

    /** 专业 */
    public static final int TYPE_MAJOR = 2;

    /** 专业学历 本科 */
    public static final int MAJOR_XL_BK = 1;
    /** 专业学历 研究生 */
    public static final int MAJOR_XL_YJS = 2;


    /**
     * 获取学院还是专业文本
     * @param type 类型
     * @return 1学院 2专业
     */
    public static final String getCollegeOrMajorLabel(Integer type) {
        if (TYPE_COLLEGE == type) {
            return "学院";
        }
        if (TYPE_MAJOR == type) {
            return "专业";
        }
        return "未知";
    }
}
