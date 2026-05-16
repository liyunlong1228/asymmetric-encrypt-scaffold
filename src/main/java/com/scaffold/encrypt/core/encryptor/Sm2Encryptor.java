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
 * SM2 国密非对称加密器实现
 * <p>
 * 使用 SM2 国密算法进行非对称加密，公钥用于加密，私钥用于解密
 *
 * <h3>特性：</h3>
 * <ul>
 *     <li>中国国家密码管理局认证的椭圆曲线公钥密码算法</li>
 *     <li>安全性高于 RSA，推荐在涉及国家安全的项目中使用</li>
 *     <li>支持 Base64 和 Hex 两种编码输出</li>
 *     <li>基于 Bouncy Castle 库实现</li>
 * </ul>
 *
 * <h3>使用示例：</h3>
 * <pre>{@code
 * // 创建上下文
 * EncryptContext context = new EncryptContext();
 * context.setPublicKey("你的SM2公钥");
 * context.setPrivateKey("你的SM2私钥");
 *
 * // 创建加密器
 * Sm2Encryptor encryptor = new Sm2Encryptor(context);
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
public class Sm2Encryptor extends AbstractEncryptor {

    /**
     * 构造函数
     *
     * @param context 加密上下文，必须包含 publicKey 和 privateKey
     * @throws IllegalArgumentException 如果公钥或私钥为空
     */
    public Sm2Encryptor(EncryptContext context) {
        super(context);
        String privateKey = context.getPrivateKey();
        String publicKey = context.getPublicKey();
        if (StringUtils.isAnyEmpty(privateKey, publicKey)) {
            throw new IllegalArgumentException("SM2 公钥和私钥均需要提供，公钥用于加密，私钥用于解密");
        }
        log.debug("初始化 SM2 加密器成功");
    }

    /**
     * 获取算法类型
     *
     * @return AlgorithmType.SM2
     */
    @Override
    public AlgorithmType algorithm() {
        return AlgorithmType.SM2;
    }

    /**
     * 使用 SM2 公钥加密数据
     *
     * @param value      待加密的原始字符串
     * @param encodeType 编码格式（Base64 或 Hex）
     * @return 加密后的字符串
     * @throws EncryptException 如果加密失败
     */
    @Override
    public String encrypt(String value, EncodeType encodeType) {
        try {
            log.debug("开始 SM2 加密，编码格式: {}", encodeType);
            if (encodeType == EncodeType.HEX) {
                return EncryptUtils.encryptBySm2Hex(value, context.getPublicKey());
            } else {
                return EncryptUtils.encryptBySm2(value, context.getPublicKey());
            }
        } catch (Exception e) {
            log.error("SM2 加密失败", e);
            throw new EncryptException("SM2 加密失败: " + e.getMessage(), e);
        }
    }

    /**
     * 使用 SM2 私钥解密数据
     *
     * @param value 待解密的字符串
     * @return 解密后的原始字符串
     * @throws EncryptException 如果解密失败
     */
    @Override
    public String decrypt(String value) {
        try {
            log.debug("开始 SM2 解密");
            return EncryptUtils.decryptBySm2(value, context.getPrivateKey());
        } catch (Exception e) {
            log.error("SM2 解密失败", e);
            throw new EncryptException("SM2 解密失败: " + e.getMessage(), e);
        }
    }
}
