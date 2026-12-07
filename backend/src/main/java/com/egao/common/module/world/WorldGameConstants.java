package com.egao.common.module.world;

import lombok.Data;

/**
 * 济世杯常量
 * @author root
 */
public class WorldGameConstants {

    /** 报名状态 成功 */
    public final static String STATE_SUCCESS = "0";
    /** 报名状态 取消 */
    public final static String STATE_CANCEL = "1";
    /** 报名状态 不通过 */
    public final static String STATE_FAIL = "2";
    /** 报名状态 待审核 */
    public final static String STATE_WAIT = "3";

    /** 比赛状态 报名 */
    public final static String GAME_STATE_APPLY = "1";
    /** 比赛状态 复赛 */
    public final static String GAME_STATE_REMATCH = "2";
    /** 比赛状态 决赛 */
    public final static String GAME_STATE_FINAL = "3";

    /** 获奖级别 一等奖 */
    public final static String PRIZE_LEVEL_1 = "1";
    /** 获奖级别 二等奖 */
    public final static String PRIZE_LEVEL_2 = "2";
    /** 获奖级别 三等奖 */
    public final static String PRIZE_LEVEL_3 = "3";
    /** 获奖级别 优秀奖 */
    public final static String PRIZE_LEVEL_4 = "4";

    /** 学生报名是否需要上传附件 是 */
    public final static String WORLD_STATE_YES = "0";
    /** 学生报名是否需要上传附件 否 */
    public final static String WORLD_STATE_NO = "1";

    /** 学生报名后是否需要审核 是 */
    public final static String CHECK_STATE_YES = "0";
    /** 学生报名后是否需要审核 否 */
    public final static String CHECK_STATE_NO = "1";

    /** 是否发布 是 */
    public final static String RELEASE_STATE_YES = "0";
    /** 是否发布 否 */
    public final static String RELEASE_STATE_NO = "1";
}
