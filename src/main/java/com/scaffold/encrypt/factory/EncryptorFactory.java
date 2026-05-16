package com.scaffold.encrypt.factory;

import com.scaffold.encrypt.core.*;
import com.scaffold.encrypt.core.encryptor.*;
import com.scaffold.encrypt.enumd.AlgorithmType;
import lombok.extern.slf4j.Slf4j;

/**
 * 加密器工厂类
 * <p>
 * 根据算法类型创建对应的加密器实例
 *
 * <h3>使用示例：</h3>
 * <pre>{@code
 * // 创建上下文
 * EncryptContext context = new EncryptContext();
 * context.setPublicKey("公钥");
 * context.setPrivateKey("私钥");
 *
 * // 通过工厂创建 RSA 加密器
 * IEncryptor encryptor = EncryptorFactory.create(AlgorithmType.RSA, context);
 *
 * // 使用加密器
 * String encrypted = encryptor.encrypt("数据", EncodeType.BASE64);
 * }</pre>
 *
 * @author Scaffold Team
 * @version 1.0.0
 * @since 2026-05-15
 */
@Slf4j
public class EncryptorFactory {

    private EncryptorFactory() {
        throw new UnsupportedOperationException("工厂类不允许实例化");
    }

    /**
     * 根据算法类型创建加密器
     *
     * @param algorithmType 算法类型
     * @param context       加密上下文
     * @return 对应的加密器实例
     * @throws IllegalArgumentException 如果算法类型不支持或上下文参数不合法
     */
    public static IEncryptor create(AlgorithmType algorithmType, EncryptContext context) {
        if (algorithmType == null) {
            throw new IllegalArgumentException("算法类型不能为空");
        }
        if (context == null) {
            throw new IllegalArgumentException("加密上下文不能为空");
        }

        log.debug("创建加密器，算法类型: {}", algorithmType);

        return switch (algorithmType) {
            case BASE64 -> new Base64Encryptor(context);
            case AES -> new AesEncryptor(context);
            case RSA -> new RsaEncryptor(context);
            case SM2 -> new Sm2Encryptor(context);
            case SM4 -> new Sm4Encryptor(context);
            default -> throw new IllegalArgumentException("不支持的算法类型: " + algorithmType);
        };
    }
}
