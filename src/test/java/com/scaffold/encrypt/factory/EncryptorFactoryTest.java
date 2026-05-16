package com.scaffold.encrypt.factory;

import com.scaffold.encrypt.EncryptUtils;
import com.scaffold.encrypt.core.EncryptContext;
import com.scaffold.encrypt.core.IEncryptor;
import com.scaffold.encrypt.enumd.AlgorithmType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * EncryptorFactory 工厂类测试
 *
 * @author Test
 */
@DisplayName("EncryptorFactory 工厂类测试")
class EncryptorFactoryTest {

    private Map<String, String> rsaKeys;
    private Map<String, String> sm2Keys;

    @BeforeEach
    void setUp() {
        rsaKeys = EncryptUtils.generateRsaKey(2048);
        sm2Keys = EncryptUtils.generateSm2Key();
    }

    @Test
    @DisplayName("创建 RSA 加密器")
    void testCreateRsaEncryptor() {
        EncryptContext context = new EncryptContext();
        context.setPublicKey(rsaKeys.get(EncryptUtils.PUBLIC_KEY));
        context.setPrivateKey(rsaKeys.get(EncryptUtils.PRIVATE_KEY));

        IEncryptor encryptor = EncryptorFactory.create(AlgorithmType.RSA, context);

        assertNotNull(encryptor);
        assertEquals(AlgorithmType.RSA, encryptor.algorithm());

        // 测试加解密功能
        String original = "工厂模式创建的RSA加密器";
        String encrypted = encryptor.encrypt(original, com.scaffold.encrypt.enumd.EncodeType.BASE64);
        String decrypted = encryptor.decrypt(encrypted);

        assertEquals(original, decrypted);
        System.out.println("✓ RSA 加密器创建成功");
    }

    @Test
    @DisplayName("创建 SM2 加密器")
    void testCreateSm2Encryptor() {
        EncryptContext context = new EncryptContext();
        context.setPublicKey(sm2Keys.get(EncryptUtils.PUBLIC_KEY));
        context.setPrivateKey(sm2Keys.get(EncryptUtils.PRIVATE_KEY));

        IEncryptor encryptor = EncryptorFactory.create(AlgorithmType.SM2, context);

        assertNotNull(encryptor);
        assertEquals(AlgorithmType.SM2, encryptor.algorithm());

        // 测试加解密功能
        String original = "SM2 加密器测试";
        String encrypted = encryptor.encrypt(original, com.scaffold.encrypt.enumd.EncodeType.BASE64);
        String decrypted = encryptor.decrypt(encrypted);

        assertEquals(original, decrypted);
        System.out.println("✓ SM2 加密器创建成功");
    }

    @Test
    @DisplayName("创建 AES 加密器")
    void testCreateAesEncryptor() {
        EncryptContext context = new EncryptContext();
        context.setPassword("1234567890123456");  // 16位

        IEncryptor encryptor = EncryptorFactory.create(AlgorithmType.AES, context);

        assertNotNull(encryptor);
        assertEquals(AlgorithmType.AES, encryptor.algorithm());

        // 测试加解密功能
        String original = "AES 对称加密器";
        String encrypted = encryptor.encrypt(original, com.scaffold.encrypt.enumd.EncodeType.BASE64);
        String decrypted = encryptor.decrypt(encrypted);

        assertEquals(original, decrypted);
        System.out.println("✓ AES 加密器创建成功");
    }

    @Test
    @DisplayName("创建 SM4 加密器")
    void testCreateSm4Encryptor() {
        EncryptContext context = new EncryptContext();
        context.setPassword("1234567890123456");

        IEncryptor encryptor = EncryptorFactory.create(AlgorithmType.SM4, context);

        assertNotNull(encryptor);
        assertEquals(AlgorithmType.SM4, encryptor.algorithm());

        // 测试加解密功能
        String original = "SM4 国密加密器";
        String encrypted = encryptor.encrypt(original, com.scaffold.encrypt.enumd.EncodeType.BASE64);
        String decrypted = encryptor.decrypt(encrypted);

        assertEquals(original, decrypted);
        System.out.println("✓ SM4 加密器创建成功");
    }

    @Test
    @DisplayName("创建 Base64 编码器")
    void testCreateBase64Encryptor() {
        EncryptContext context = new EncryptContext();

        IEncryptor encoder = EncryptorFactory.create(AlgorithmType.BASE64, context);

        assertNotNull(encoder);
        assertEquals(AlgorithmType.BASE64, encoder.algorithm());

        // 测试编解码功能
        String original = "Base64 编码器";
        String encoded = encoder.encrypt(original, com.scaffold.encrypt.enumd.EncodeType.BASE64);
        String decoded = encoder.decrypt(encoded);

        assertEquals(original, decoded);
        System.out.println("✓ Base64 编码器创建成功");
    }

    @Test
    @DisplayName("空算法类型应抛异常")
    void testNullAlgorithm() {
        EncryptContext context = new EncryptContext();

        assertThrows(IllegalArgumentException.class,
            () -> EncryptorFactory.create(null, context));
            
        System.out.println("✓ 空算法类型异常校验通过");
    }

    @Test
    @DisplayName("空上下文应抛异常")
    void testNullContext() {
        assertThrows(IllegalArgumentException.class,
            () -> EncryptorFactory.create(AlgorithmType.RSA, null));
            
        System.out.println("✓ 空上下文异常校验通过");
    }
}
