package com.egao.common.core.utils;

import cn.hutool.core.bean.BeanUtil;
import com.egao.common.module.company.entity.vo.CompanyListVO;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 企业数据脱敏工具类
 * 专门用于对企业相关数据进行脱敏处理
 * @author system
 */
public class CompanyMaskUtil {

    private CompanyMaskUtil() {
    }

    /**
     * 批量脱敏企业列表数据
     * @param companyListVOList 原始企业列表
     * @return 脱敏后的企业列表
     */
    public static List<CompanyListVO> maskCompanyList(List<CompanyListVO> companyListVOList) {
        if (companyListVOList == null || companyListVOList.isEmpty()) {
            return companyListVOList;
        }

        return companyListVOList.stream().map(CompanyMaskUtil::maskCompany).collect(Collectors.toList());
    }

    /**
     * 脱敏单个企业数据
     * @param company 原始企业数据
     * @return 脱敏后的企业数据
     */
    public static CompanyListVO maskCompany(CompanyListVO company) {
        if (company == null) {
            return null;
        }

        CompanyListVO masked = new CompanyListVO();
        BeanUtil.copyProperties(company, masked);

        // 企业名称脱敏
        masked.setName(DataMaskUtil.maskCompanyName(company.getName()));
        // 统一社会信用代码脱敏
        masked.setOrganizationCode(DataMaskUtil.maskOrganizationCode(company.getOrganizationCode()));
        // 联系人脱敏
        masked.setContactName(DataMaskUtil.maskName(company.getContactName()));
        // 联系电话脱敏
        masked.setContactMobile(DataMaskUtil.maskMobile(company.getContactMobile()));
        // 邮箱脱敏
        masked.setContactEmail(DataMaskUtil.maskEmail(company.getContactEmail()));

        return masked;
    }

    /**
     * 脱敏企业详细地址
     * @param address 原始地址
     * @return 脱敏后的地址
     */
    public static String maskAddress(String address) {
        return DataMaskUtil.maskAddress(address);
    }
}
