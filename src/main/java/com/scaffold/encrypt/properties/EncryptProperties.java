package com.scaffold.encrypt.properties;

import com.scaffold.encrypt.enumd.AlgorithmType;
import com.scaffold.encrypt.enumd.EncodeType;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * 加密配置属性
 * <p>
 * 通过 application.yml 或 application.properties 配置加密参数
 *
 * <h3>配置示例（application.yml）：</h3>
 * <pre>{@code
 * scaffold:
 *   encrypt:
 *     enable: true                    # 是否启用加密
 *     algorithm: RSA                  # 默认算法：RSA/SM2/AES/SM4/BASE64
 *     password: your-aes-password    # 对称加密密码（AES/SM4）
 *     public-key: your-public-key    # 非对称加密公钥（RSA/SM2）
 *     private-key: your-private-key  # 非对称加密私钥（RSA/SM2）
 *     encode: BASE64                 # 编码格式：BASE64/HEX
 * }</pre>
 *
 * @author Scaffold Team
 * @version 1.0.0
 * @since 2026-05-15
 */
@Data
@ConfigurationProperties(prefix = "scaffold.encrypt")
public class EncryptProperties {

    /**
     * 是否启用加密功能
     */
    private Boolean enable = true;

    /**
     * 默认加密算法
     */
    private AlgorithmType algorithm = AlgorithmType.RSA;

    /**
     * 对称加密密码（用于 AES、SM4 算法）
     */
    private String password;

    /**
     * 公钥（用于 RSA、SM2 非对称加密的加密操作）
     */
    private String publicKey;

    /**
     * 私钥（用于 RSA、SM2 非对称加密的解密操作）
     */
    private String privateKey;

    /**
     * 编码方式（Base64 或 Hex）
     */
    private EncodeType encode = EncodeType.BASE64;
}
