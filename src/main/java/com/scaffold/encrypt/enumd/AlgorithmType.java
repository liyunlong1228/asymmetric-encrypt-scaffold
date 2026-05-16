package com.scaffold.encrypt.enumd;

import com.scaffold.encrypt.core.encryptor.*;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 加密算法类型枚举
 * <p>
 * 定义所有支持的加密算法类型，每种算法对应一个具体的加密器实现类
 *
 * @author Scaffold Team
 * @version 1.0.0
 * @since 2026-05-15
 */
@Getter
@AllArgsConstructor
public enum AlgorithmType {

    /**
     * 默认算法（根据配置动态决定）
     */
    DEFAULT(null),

    /**
     * Base64 编码（严格来说不是加密，而是编码）
     */
    BASE64(Base64Encryptor.class),

    /**
     * AES 对称加密算法
     * <p>
     * 支持三种密钥长度：
     * <ul>
     *     <li>AES-128: 16 位密钥</li>
     *     <li>AES-192: 24 位密钥</li>
     *     <li>AES-256: 32 位密钥</li>
     * </ul>
     */
    AES(AesEncryptor.class),

    /**
     * RSA 非对称加密算法
     * <p>
     * 公钥加密，私钥解密
     * 支持的密钥长度：1024、2048、4096 位
     */
    RSA(RsaEncryptor.class),

    /**
     * SM2 国密非对称加密算法
     * <p>
     * 中国国家密码管理局认证的椭圆曲线公钥密码算法
     * 公钥加密，私钥解密
     * 安全性高于 RSA
     */
    SM2(Sm2Encryptor.class),

    /**
     * SM4 国密对称加密算法
     * <p>
     * 中国国家密码管理局认证的分组密码算法
     * 密钥长度固定为 128 位（16 字节）
     */
    SM4(Sm4Encryptor.class);

    /**
     * 对应的加密器实现类
     */
    private final Class<? extends AbstractEncryptor> clazz;
}
