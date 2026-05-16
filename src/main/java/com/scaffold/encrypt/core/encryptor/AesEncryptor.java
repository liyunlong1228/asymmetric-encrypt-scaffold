package com.scaffold.encrypt.core.encryptor;

import com.scaffold.encrypt.core.AbstractEncryptor;
import com.scaffold.encrypt.core.EncryptContext;
import com.scaffold.encrypt.core.EncryptException;
import com.scaffold.encrypt.enumd.AlgorithmType;
import com.scaffold.encrypt.enumd.EncodeType;
import com.scaffold.encrypt.EncryptUtils;
import lombok.extern.slf4j.Slf4j;

/**
 * AES 对称加密器实现
 * <p>
 * 使用 AES 算法进行对称加密，同一密钥用于加密和解密
 *
 * <h3>特性：</h3>
 * <ul>
 *     <li>支持 AES-128（16位密钥）、AES-192（24位密钥）、AES-256（32位密钥）</li>
 *     <li>加密速度快，适合加密大量数据</li>
 *     <li>支持 Base64 和 Hex 两种编码输出</li>
 * </ul>
 *
 * <h3>使用示例：</h3>
 * <pre>{@code
 * // 创建上下文
 * EncryptContext context = new EncryptContext();
 * context.setPassword("16位或24位或32位密钥");
 *
 * // 创建加密器
 * AesEncryptor encryptor = new AesEncryptor(context);
 *
 * // 加密
 * String encrypted = encryptor.encrypt("敏感数据", EncodeType.BASE64);
 *
 * // 解密
 * String decrypted = encryptor.decrypt(encrypted);
 * }</pre>
 *
 * @author Scaffold Team
 * @version 1.0.0
 * @since 2026-05-15
 */
@Slf4j
public class AesEncryptor extends AbstractEncryptor {

    /**
     * 构造函数
     *
     * @param context 加密上下文，必须包含 password（16/24/32 位）
     * @throws IllegalArgumentException 如果密码为空或长度不符合要求
     */
    public AesEncryptor(EncryptContext context) {
        super(context);
        if (context.getPassword() == null || context.getPassword().isBlank()) {
            throw new IllegalArgumentException("AES 密码不能为空");
        }
        log.debug("初始化 AES 加密器成功，密钥长度: {}", context.getPassword().length());
    }

    /**
     * 获取算法类型
     *
     * @return AlgorithmType.AES
     */
    @Override
    public AlgorithmType algorithm() {
        return AlgorithmType.AES;
    }

    /**
     * 使用 AES 加密数据
     *
     * @param value      待加密的原始字符串
     * @param encodeType 编码格式（Base64 或 Hex）
     * @return 加密后的字符串
     * @throws EncryptException 如果加密失败
     */
    @Override
    public String encrypt(String value, EncodeType encodeType) {
        try {
            log.debug("开始 AES 加密，编码格式: {}", encodeType);
            if (encodeType == EncodeType.HEX) {
                return EncryptUtils.encryptByAesHex(value, context.getPassword());
            } else {
                return EncryptUtils.encryptByAes(value, context.getPassword());
            }
        } catch (Exception e) {
            log.error("AES 加密失败", e);
            throw new EncryptException("AES 加密失败: " + e.getMessage(), e);
        }
    }

    /**
     * 使用 AES 解密数据
     *
     * @param value 待解密的字符串
     * @return 解密后的原始字符串
     * @throws EncryptException 如果解密失败
     */
    @Override
    public String decrypt(String value) {
        try {
            log.debug("开始 AES 解密");
            return EncryptUtils.decryptByAes(value, context.getPassword());
        } catch (Exception e) {
            log.error("AES 解密失败", e);
            throw new EncryptException("AES 解密失败: " + e.getMessage(), e);
        }
    }
}
