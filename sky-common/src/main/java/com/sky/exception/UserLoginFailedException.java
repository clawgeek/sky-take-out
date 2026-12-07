package com.sky.exception;

/**
 * 用户登录失败异常
 */
public class UserLoginFailedException extends BaseException {
    public UserLoginFailedException() {
    }

    public UserLoginFailedException(String msg) {
        super(msg);
    }
}
