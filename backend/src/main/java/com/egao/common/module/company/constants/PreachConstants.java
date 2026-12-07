package com.egao.common.module.company.constants;

/**
 * 宣讲会常量工具类
 *
 * @author dl
 */
public class PreachConstants {

    /** 取消状态 正常 */
    public final static Integer INVALID = 0;
    /** 取消状态 取消 */
    public final static Integer INVALID_CANCEL = 1;

    /** 审核状态 待审核 */
    public final static String STATE_WAIT = "0";
    /** 审核状态 通过 */
    public final static String STATE_PASS = "1";
    /** 审核状态 不通过 */
    public final static String STATE_FAIL = "2";

    /**
     * 场地预约记录业务类型
     */
    public final static Integer fieldRecordType = 1;

    /**
     * 取消状态
     */
    public final static int cancelType = 1;

    /**
     * 举办时间
     */
    public final static String APPLY_TIME = "selectTime";

    /** 参与人员审核状态 审核通过 */
    public final static String WORKER_STATE_SUCCESS = "0";
    /** 参与人员审核状态 审核不通过 */
    public final static String WORKER_STATE_FAIL = "1";
    /** 参与人员审核状态 待审核 */
    public final static String WORKER_STATE_WAIT_CHECK = "2";
    /** 参与人员审核状态 待完善 */
    public final static String WORKER_STATE_WAIT = "3";

    /** 录入车牌状态 已录入 */
    public final static String CAR_STATE_SUCCESS = "0";
    /** 录入车牌状态 待录入 */
    public final static String CAR_STATE_WAIT = "1";
    /** 录入车牌状态 无车不需要录入 */
    public final static String CAR_STATE_DONT_NEED = "2";
}
