package com.scaffold.encrypt.core.encryptor;

import com.scaffold.encrypt.core.AbstractEncryptor;
import com.scaffold.encrypt.core.EncryptContext;
import com.scaffold.encrypt.core.EncryptException;
import com.scaffold.encrypt.enumd.AlgorithmType;
import com.scaffold.encrypt.enumd.EncodeType;
import com.scaffold.encrypt.EncryptUtils;
import lombok.extern.slf4j.Slf4j;

/**
 * Base64 编码/解码器
 * <p>
 * 严格来说，Base64 不是加密算法，而是一种编码方式
 * 但为了统一接口，将其封装为加密器的形式
 *
 * @author Scaffold Team
 * @version 1.0.0
 * @since 2026-05-15
 */
@Slf4j
public class Base64Encryptor extends AbstractEncryptor {

    /**
     * 构造函数
     *
     * @param context 加密上下文（Base64 不需要额外配置）
     */
    public Base64Encryptor(EncryptContext context) {
        super(context);
        log.debug("初始化 Base64 编码器成功");
    }

    /**
     * 获取算法类型
     *
     * @return AlgorithmType.BASE64
     */
    @Override
    public AlgorithmType algorithm() {
        return AlgorithmType.BASE64;
    }

    /**
     * Base64 编码（忽略 encodeType 参数，始终使用 Base64）
     *
     * @param value      待编码的原始字符串
     * @param encodeType 编码格式（忽略此参数）
     * @return Base64 编码后的字符串
     * @throws EncryptException 如果编码失败
     */
    @Override
    public String encrypt(String value, EncodeType encodeType) {
        try {
            log.debug("开始 Base64 编码");
            return EncryptUtils.encryptByBase64(value);
        } catch (Exception e) {
            log.error("Base64 编码失败", e);
            throw new EncryptException("Base64 编码失败: " + e.getMessage(), e);
        }
    }

    /**
     * Base64 解码
     *
     * @param value 待解码的 Base64 字符串
     * @return 解码后的原始字符串
     * @throws EncryptException 如果解码失败
     */
    @Override
    public String decrypt(String value) {
        try {
            log.debug("开始 Base64 解码");
            return EncryptUtils.decryptByBase64(value);
        } catch (Exception e) {
            log.error("Base64 解码失败", e);
            throw new EncryptException("Base64 解码失败: " + e.getMessage(), e);
        }
    }
}
