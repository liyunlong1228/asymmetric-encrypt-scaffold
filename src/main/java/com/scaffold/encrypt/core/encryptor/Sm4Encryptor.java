package com.scaffold.encrypt.core.encryptor;

import com.scaffold.encrypt.core.AbstractEncryptor;
import com.scaffold.encrypt.core.EncryptContext;
import com.scaffold.encrypt.core.EncryptException;
import com.scaffold.encrypt.enumd.AlgorithmType;
import com.scaffold.encrypt.enumd.EncodeType;
import com.scaffold.encrypt.EncryptUtils;
import lombok.extern.slf4j.Slf4j;

/**
 * SM4 国密对称加密器实现
 * <p>
 * 使用 SM4 国密算法进行对称加密，同一密钥用于加密和解密
 *
 * <h3>特性：</h3>
 * <ul>
 *     <li>中国国家密码管理局认证的分组密码算法</li>
 *     <li>密钥长度固定为 128 位（16 字节）</li>
 *     <li>分组长度为 128 位</li>
 *     <li>与 AES 相比，SM4 在国内有更好的政策支持</li>
 * </ul>
 *
 * <h3>使用示例：</h3>
 * <pre>{@code
 * // 创建上下文
 * EncryptContext context = new EncryptContext();
 * context.setPassword("16位密钥");
 *
 * // 创建加密器
 * Sm4Encryptor encryptor = new Sm4Encryptor(context);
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
public class Sm4Encryptor extends AbstractEncryptor {

    /**
     * 构造函数
     *
     * @param context 加密上下文，必须包含 password（16位）
     * @throws IllegalArgumentException 如果密码为空或长度不是16位
     */
    public Sm4Encryptor(EncryptContext context) {
        super(context);
        if (context.getPassword() == null || context.getPassword().isBlank()) {
            throw new IllegalArgumentException("SM4 密码不能为空");
        }
        if (context.getPassword().length() != 16) {
            throw new IllegalArgumentException("SM4 密码长度必须为 16 位，当前长度: " + context.getPassword().length());
        }
        log.debug("初始化 SM4 加密器成功");
    }

    /**
     * 获取算法类型
     *
     * @return AlgorithmType.SM4
     */
    @Override
    public AlgorithmType algorithm() {
        return AlgorithmType.SM4;
    }

    /**
     * 使用 SM4 加密数据
     *
     * @param value      待加密的原始字符串
     * @param encodeType 编码格式（Base64 或 Hex）
     * @return 加密后的字符串
     * @throws EncryptException 如果加密失败
     */
    @Override
    public String encrypt(String value, EncodeType encodeType) {
        try {
            log.debug("开始 SM4 加密，编码格式: {}", encodeType);
            if (encodeType == EncodeType.HEX) {
                return EncryptUtils.encryptBySm4Hex(value, context.getPassword());
            } else {
                return EncryptUtils.encryptBySm4(value, context.getPassword());
            }
        } catch (Exception e) {
            log.error("SM4 加密失败", e);
            throw new EncryptException("SM4 加密失败: " + e.getMessage(), e);
        }
    }

    /**
     * 使用 SM4 解密数据
     *
     * @param value 待解密的字符串
     * @return 解密后的原始字符串
     * @throws EncryptException 如果解密失败
     */
    @Override
    public String decrypt(String value) {
        try {
            log.debug("开始 SM4 解密");
            return EncryptUtils.decryptBySm4(value, context.getPassword());
        } catch (Exception e) {
            log.error("SM4 解密失败", e);
            throw new EncryptException("SM4 解密失败: " + e.getMessage(), e);
        }
    }
}
