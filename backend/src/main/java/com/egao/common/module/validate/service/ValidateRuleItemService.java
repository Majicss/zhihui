package com.egao.common.module.validate.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.module.validate.entity.ValidateRule;
import com.egao.common.module.validate.entity.ValidateRuleItem;

public interface ValidateRuleItemService extends IService<ValidateRuleItem> {

    /**
     * 添加验证规则子项
     * @param validateRuleItem
     * @return
     */
    JsonResult insertValidateRuleItem(ValidateRuleItem validateRuleItem);

    /**
     * 修改验证规则子项
     * @param validateRuleItem
     * @return
     */
    JsonResult updateValidateRuleItem(ValidateRuleItem validateRuleItem);

    /**
     * 删除验证规则子项
     * @param id
     * @return
     */
    JsonResult deleteValidateRuleItem(Integer id);
}
