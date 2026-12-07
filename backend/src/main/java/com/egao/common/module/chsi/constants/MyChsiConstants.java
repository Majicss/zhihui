package com.egao.common.module.chsi.constants;


/**
 * 学信网类
 * @author jrn
 */
public class MyChsiConstants {

    // APP名称
    public static final String APP_NAME = System.getenv("ZHIHUI_APP_NAME");
    // 学信网公钥（需从配置文件或安全存储中读取）
    public static final String PUBLIC_CHSI_KEY = System.getenv("ZHIHUI_PUBLIC_CHSI_KEY");
    // 学校私钥（硬编码风险，建议加密存储）
    public static final String PRIVATE_SCH_KEY = System.getenv("ZHIHUI_PRIVATE_SCH_KEY");
    // 授权码（敏感信息，不应明文存储）
    public static final String AUTH_CODE = System.getenv("ZHIHUI_AUTH_CODE");
    // 用户号（业务标识）
    public static final String CUST_NUM = System.getenv("ZHIHUI_CUST_NUM");
    // API地址
    public static final String APPLY_URL = System.getenv("ZHIHUI_APPLY_URL");
    public static final String DATAOPT_URL = System.getenv("ZHIHUI_DATAOPT_URL");

    //公司规模
    public static final String COMPANY_SCALE_SIZE_1_49 = "1-49人";
    public static final String COMPANY_SCALE_SIZE_50_99 = "50-99人";
    public static final String COMPANY_SCALE_SIZE_100_499 = "100-499人";
    public static final String COMPANY_SCALE_SIZE_500_999 = "500-999人";
    public static final String COMPANY_SCALE_SIZE_1000_4999 = "1000-4999人";
    public static final String COMPANY_SCALE_SIZE_5000_UP = "5000以上";


    //公司性质
    public static final String COMPANY_NATURE_STATE_OWNED_ENTERPRISE = "国有企业";
    public static final String COMPANY_NATURE_JOINT_STOCK_COMPANY = "股份制企业";
    public static final String COMPANY_NATURE_PRIVATE_ENTERPRISE = "民营企业";
    public static final String COMPANY_NATURE_LISTED_COMPANY = "上市公司";
    public static final String COMPANY_NATURE_HMT_COMPANY = "港澳台公司";
    public static final String COMPANY_NATURE_JOINT_VENTURE = "合资企业";
    public static final String COMPANY_NATURE_FOREIGN_WHOLLY_OWNED_REP_OFFICE = "外商独资/外企代表处";
    public static final String COMPANY_NATURE_GOVERNMENT_INSTITUTION_NONPROFIT = "机关/事业单位/非营利机构";
    public static final String COMPANY_NATURE_OTHER = "其他";


    // 学历要求
    // 博士及以上 (代码 01)
    public static final String DEGREE_DOCTOR_OR_ABOVE = "01";
    // 硕士及以上 (代码 11)
    public static final String DEGREE_MASTER_OR_ABOVE = "11";
    // 本科及以上 (代码 31)
    public static final String DEGREE_BACHELOR_OR_ABOVE = "31";
    // 专科及以上 (代码 41)
    public static final String DEGREE_COLLEGE_OR_ABOVE = "41";
    // 不限 (代码 51)
    public static final String DEGREE_NO_LIMIT = "51";

    // 职位性质
    /** 全职 (代码 01) */
    public static final String JOB_TYPE_FULL_TIME = "01";
    /** 兼职 (代码 02) */
    public static final String JOB_TYPE_PART_TIME = "02";
    /** 实习 (代码 03) */
    public static final String JOB_TYPE_INTERNSHIP = "03";

    // OPT_RESULT
    // 操作成功
    public static final String OPT_RESULT_OK = "00000000";
    // 参数错误
    public static final String OPT_RESULT_PARAM_ERROR = "10000001";
    // 请求已受理
    public static final String OPT_RESULT_REQUEST_ACCEPTED = "10000002";
    // 请求受理失败，请重试
    public static final String OPT_RESULT_REQUEST_ACCEPT_FAILED = "10000003";
    // 数据上报失败，详看errorDesc
    public static final String OPT_RESULT_DATA_UPLOAD_FAILED = "10000004";
    // 服务异常，请联系管理员
    public static final String OPT_RESULT_SERVICE_EXCEPTION = "99999999";

    //Chsi Record State
    // 待报
    public static final Integer CHSI_RECORD_STATE_WAIT = 0;
    // 上报成功
    public static final Integer CHSI_RECORD_STATE_SUCCESS = 1;
    // 上报失败
    public static final Integer CHSI_RECORD_STATE_FAILED = 2;

    //Chsi position Chsi_flag
    // 未上报
    public static final Integer CHSI_FLAG_NOT_REPORT = 0;
    // 已上报
    public static final Integer CHSI_FLAG_REPORT = 1;

    //Chsi position state
    //正常
    public static final Integer CHSI_STATE_VALID = 0;
    //失效
    public static final Integer CHSI_STATE_INVALID = 1;

    //chsi record type
    //添加
    public static final Integer CHSI_RECORD_TYPE_ADD = 0;
    //更新
    public static final Integer CHSI_RECORD_TYPE_UPDATE = 1;
    //删除
    public static final Integer CHSI_RECORD_TYPE_OFFLINE = 2;



    //chsi dict type
    //areaCode
    public static final String CHSI_DICT_TYPE_AREA_CODE = "areaCode";
    //industry
    public static final String CHSI_DICT_TYPE_INDUSTRY = "industry";
    //categoryCode
    public static final String CHSI_DICT_TYPE_CATEGORY_CODE = "categoryCode";
    //optResultCode
    public static final String CHSI_DICT_TYPE_OPT_RESULT_CODE = "optResultCode";
    //companyScale
    public static final String CHSI_DICT_TYPE_COMPANY_SCALE = "companyScale";
    //companyType
    public static final String CHSI_DICT_TYPE_COMPANY_TYPE = "companyType";
    //degreeType
    public static final String CHSI_DICT_TYPE_DEGREE_TYPE = "degreeType";
    //jobType
    public static final String CHSI_DICT_TYPE_JOB_TYPE = "jobType";


}
