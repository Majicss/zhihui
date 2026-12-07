package com.egao.common.core.utils;

/**
 * 数据脱敏工具类
 * 用于对敏感数据进行脱敏处理，防止信息泄露
 * @author system
 */
public class DataMaskUtil {

    private DataMaskUtil() {
    }

    /**
     * 手机号脱敏
     * 示例：13812345678 → 138****5678
     */
    public static String maskMobile(String mobile) {
        if (mobile == null || mobile.length() < 7) {
            return mobile;
        }
        int length = mobile.length();
        String prefix = mobile.substring(0, 3);
        String suffix = mobile.substring(length - 4);
        return prefix + "****" + suffix;
    }

    /**
     * 固定电话脱敏
     * 示例：010-12345678 → 010-****5678
     */
    public static String maskPhone(String phone) {
        if (phone == null || phone.length() < 7) {
            return phone;
        }
        int length = phone.length();
        String suffix = phone.substring(length - 4);
        return "****-" + suffix;
    }

    /**
     * 姓名脱敏
     * 单字：张* / 张某
     * 两字：张* / 张某
     * 两字以上：张*林 / 张某林
     * @param useChar 使用字符，false用*，true用某
     */
    public static String maskName(String name, boolean useChar) {
        if (name == null || name.isEmpty()) {
            return name;
        }
        char maskChar = useChar ? '某' : '*';
        int length = name.length();
        if (length == 1) {
            return name.charAt(0) + "" + maskChar;
        } else if (length == 2) {
            return name.charAt(0) + "" + maskChar;
        } else {
            return name.charAt(0) + "" + maskChar + name.substring(length - 1);
        }
    }

    /**
     * 姓名脱敏（默认用*）
     */
    public static String maskName(String name) {
        return maskName(name, false);
    }

    /**
     * 身份证脱敏
     * 示例：110101199001011234 → 11010119********34
     */
    public static String maskIdCard(String idCard) {
        if (idCard == null || idCard.length() < 8) {
            return idCard;
        }
        int length = idCard.length();
        String prefix = idCard.substring(0, 6);
        String suffix = idCard.substring(length - 4);
        String mask = "";
        for (int i = 0; i < length - 10; i++) {
            mask += "*";
        }
        return prefix + mask + suffix;
    }

    /**
     * 邮箱脱敏
     * 示例：test@163.com → t***t@163.com
     */
    public static String maskEmail(String email) {
        if (email == null || !email.contains("@")) {
            return email;
        }
        String[] parts = email.split("@");
        String left = parts[0];
        String right = parts[1];
        if (left.length() <= 2) {
            return left.charAt(0) + "***@" + right;
        }
        return left.charAt(0) + "***" + left.charAt(left.length() - 1) + "@" + right;
    }

    /**
     * 企业名称脱敏
     * 保留首尾字符，中间用*替代
     * 示例：阿里巴巴（中国）有限公司 → 阿里巴***）有限公司
     */
    public static String maskCompanyName(String name) {
        if (name == null || name.length() <= 4) {
            return name;
        }
        int maskLength = Math.min(name.length() / 3, 5);
        StringBuilder mask = new StringBuilder();
        for (int i = 0; i < maskLength; i++) {
            mask.append("*");
        }
        return name.substring(0, 2) + mask + name.substring(name.length() - 2);
    }

    /**
     * 企业名称脱敏（简化版）
     * 示例：阿里巴巴（中国）有限公司 → 阿里巴***公司
     */
    public static String maskCompanyNameSimple(String name) {
        if (name == null || name.length() <= 4) {
            return name;
        }
        return name.substring(0, 3) + "***" + name.substring(name.length() - 2);
    }

    /**
     * 地址脱敏
     * 保留前6位，后面的用***代替
     * 示例：北京市朝阳区某某路123号 → 北京市朝阳区***
     */
    public static String maskAddress(String address) {
        if (address == null || address.length() <= 6) {
            return address;
        }
        return address.substring(0, 6) + "***";
    }

    /**
     * 统一社会信用代码脱敏
     * 示例：91110000MA00ABCD12 → 91110000***CD12
     */
    public static String maskOrganizationCode(String code) {
        if (code == null || code.length() < 8) {
            return code;
        }
        int length = code.length();
        String prefix = code.substring(0, 6);
        String suffix = code.substring(length - 4);
        return prefix + "****" + suffix;
    }

    /**
     * 银行卡脱敏
     * 示例：6222021234567890123 → ************0123
     */
    public static String maskBankCard(String cardNo) {
        if (cardNo == null || cardNo.length() < 8) {
            return cardNo;
        }
        int length = cardNo.length();
        String suffix = cardNo.substring(length - 4);
        String mask = "";
        for (int i = 0; i < length - 4; i++) {
            mask += "*";
        }
        return mask + suffix;
    }

    /**
     * 判断是否为空或空白
     */
    public static boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }
}
