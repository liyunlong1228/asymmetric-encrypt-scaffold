package com.scaffold.encrypt.core;

/**
 * 加密异常类
 * <p>
 * 用于封装加密/解密过程中出现的所有异常
 *
 * @author Scaffold Team
 * @version 1.0.0
 * @since 2026-05-15
 */
public class EncryptException extends RuntimeException {

    /**
     * 构造函数
     *
     * @param message 异常消息
     */
    public EncryptException(String message) {
        super(message);
    }

    /**
     * 构造函数
     *
     * @param message 异常消息
     * @param cause   原始异常
     */
    public EncryptException(String message, Throwable cause) {
        super(message, cause);
    }
}
