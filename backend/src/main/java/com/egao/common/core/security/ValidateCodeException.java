package com.egao.common.core.security;

import org.springframework.security.core.AuthenticationException;

/**
 * 登录验证码异常处理
 * @author lym
 * @date 2023/11/1 9:38
 */
public class ValidateCodeException extends AuthenticationException {

    public ValidateCodeException(String msg) {
        super(msg);
    }
}
