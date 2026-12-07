package com.egao.common.module.pushInformation;

/**
 * 推送信息常量
 * @author lym
 * @date 2024/8/23 17:20
 */
public class PushInformationConstants {

    /** 推送状态 推送成功 */
    public static final int PUSH_STATE_SUCCESS = 0;
    /** 推送状态 待推送 */
    public static final int PUSH_STATE_WAIT = 1;
    /** 推送状态 待审核通过 */
    public static final int PUSH_STATE_CHECK = 2;

    /** 查看状态 已查看 */
    public static final int READ_STATE_READ = 0;
    /** 查看状态 待查看 */
    public static final int READ_STATE_WAIT = 1;

    /** 简历发送状态 已发送 */
    public static final int RESUME_STATE_SEND = 0;
    /** 简历发送状态 待发送 */
    public static final int RESUME_STATE_WAIT = 1;

    /** 信息类型 招聘信息 */
    public static final int CATEGORY_RECRUIT = 1;
    /** 信息类型 校内宣讲会 */
    public static final int CATEGORY_PREACH = 2;
    /** 信息类型 空中宣讲会 */
    public static final int CATEGORY_PREACH_CLOUD = 3;

    /** 企业微信推送地址 */
    public static final String ENTERPRISES_WECHAT__URL = "http://127.0.0.1/m/#/wechat/index?router=pushInformation";

}
