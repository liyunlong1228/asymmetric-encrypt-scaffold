package com.scaffold.encrypt.core.encryptor;

import com.scaffold.encrypt.core.AbstractEncryptor;
import com.scaffold.encrypt.core.EncryptContext;
import com.scaffold.encrypt.core.EncryptException;
import com.scaffold.encrypt.enumd.AlgorithmType;
import com.scaffold.encrypt.enumd.EncodeType;
import com.scaffold.encrypt.EncryptUtils;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.utils.StringUtils;

/**
 * RSA 非对称加密器实现
 * <p>
 * 使用 RSA 算法进行非对称加密，公钥用于加密，私钥用于解密
 *
 * <h3>特性：</h3>
 * <ul>
 *     <li>支持 1024/2048/4096 位密钥长度</li>
 *     <li>支持 Base64 和 Hex 两种编码输出</li>
 *     <li>安全性高，适合加密少量敏感数据（如对称密钥）</li>
 * </ul>
 *
 * <h3>使用示例：</h3>
 * <pre>{@code
 * // 创建上下文
 * EncryptContext context = new EncryptContext();
 * context.setPublicKey("你的RSA公钥");
 * context.setPrivateKey("你的RSA私钥");
 *
 * // 创建加密器
 * RsaEncryptor encryptor = new RsaEncryptor(context);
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
public class RsaEncryptor extends AbstractEncryptor {

    /**
     * 构造函数
     *
     * @param context 加密上下文，必须包含 publicKey 和 privateKey
     * @throws IllegalArgumentException 如果公钥或私钥为空
     */
    public RsaEncryptor(EncryptContext context) {
        super(context);
        String privateKey = context.getPrivateKey();
        String publicKey = context.getPublicKey();
        if (StringUtils.isAnyEmpty(privateKey, publicKey)) {
            throw new IllegalArgumentException("RSA 公钥和私钥均需要提供，公钥用于加密，私钥用于解密");
        }
        log.debug("初始化 RSA 加密器成功");
    }

    /**
     * 获取算法类型
     *
     * @return AlgorithmType.RSA
     */
    @Override
    public AlgorithmType algorithm() {
        return AlgorithmType.RSA;
    }

    /**
     * 使用 RSA 公钥加密数据
     *
     * @param value      待加密的原始字符串
     * @param encodeType 编码格式（Base64 或 Hex）
     * @return 加密后的字符串
     * @throws EncryptException 如果加密失败
     */
    @Override
    public String encrypt(String value, EncodeType encodeType) {
        try {
            log.debug("开始 RSA 加密，编码格式: {}", encodeType);
            if (encodeType == EncodeType.HEX) {
                return EncryptUtils.encryptByRsaHex(value, context.getPublicKey());
            } else {
                return EncryptUtils.encryptByRsa(value, context.getPublicKey());
            }
        } catch (Exception e) {
            log.error("RSA 加密失败", e);
            throw new EncryptException("RSA 加密失败: " + e.getMessage(), e);
        }
    }

    /**
     * 使用 RSA 私钥解密数据
     *
     * @param value 待解密的字符串
     * @return 解密后的原始字符串
     * @throws EncryptException 如果解密失败
     */
    @Override
    public String decrypt(String value) {
        try {
            log.debug("开始 RSA 解密");
            return EncryptUtils.decryptByRsa(value, context.getPrivateKey());
        } catch (Exception e) {
            log.error("RSA 解密失败", e);
            throw new EncryptException("RSA 解密失败: " + e.getMessage(), e);
        }
    }
}
