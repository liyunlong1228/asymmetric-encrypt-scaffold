package com.scaffold.encrypt.core;

import lombok.Data;

/**
 * 加密上下文
 * <p>
 * 用于在加密器之间传递必要的配置参数，如密钥、公钥、私钥等
 *
 * <h3>使用场景：</h3>
 * <ul>
 *     <li>非对称加密：传递公钥和私钥</li>
 *     <li>对称加密：传递密码</li>
 *     <li>编码格式：指定输出格式（Base64/Hex）</li>
 * </ul>
 *
 * @author Scaffold Team
 * @version 1.0.0
 * @since 2026-05-15
 */
@Data
public class EncryptContext {

    /**
     * 加密算法类型
     */
    private AlgorithmType algorithm;

    /**
     * 对称加密的密码（AES、SM4）
     */
    private String password;

    /**
     * 非对称加密的公钥（RSA、SM2）
     */
    private String publicKey;

    /**
     * 非对称加密的私钥（RSA、SM2）
     */
    private String privateKey;

    /**
     * 编码方式（Base64 或 Hex）
     */
    private EncodeType encode;
}
