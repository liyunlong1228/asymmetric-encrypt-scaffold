package com.scaffold.encrypt.core.encryptor;

import com.scaffold.encrypt.EncryptUtils;
import com.scaffold.encrypt.core.EncryptContext;
import com.scaffold.encrypt.enumd.AlgorithmType;
import com.scaffold.encrypt.enumd.EncodeType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 加密器实现类测试
 *
 * @author Test
 */
@DisplayName("加密器实现类测试")
class EncryptorTests {

    private Map<String, String> rsaKeys;
    private Map<String, String> sm2Keys;

    @BeforeEach
    void setUp() {
        rsaKeys = EncryptUtils.generateRsaKey(2048);
        sm2Keys = EncryptUtils.generateSm2Key();
    }

    @Nested
    @DisplayName("RSA 加密器测试")
    class RsaEncryptorTest {

        @Test
        @DisplayName("RSA 加密器基本功能")
        void testBasicFunctionality() {
            EncryptContext context = new EncryptContext();
            context.setPublicKey(rsaKeys.get(EncryptUtils.PUBLIC_KEY));
            context.setPrivateKey(rsaKeys.get(EncryptUtils.PRIVATE_KEY));

            RsaEncryptor encryptor = new RsaEncryptor(context);

            assertEquals(AlgorithmType.RSA, encryptor.algorithm());

            String original = "RSA 加密器测试";
            String encrypted = encryptor.encrypt(original, EncodeType.BASE64);
            String decrypted = encryptor.decrypt(encrypted);

            assertEquals(original, decrypted);
        }

        @Test
        @DisplayName("RSA 加密器 Hex 编码")
        void testHexEncoding() {
            EncryptContext context = new EncryptContext();
            context.setPublicKey(rsaKeys.get(EncryptUtils.PUBLIC_KEY));
            context.setPrivateKey(rsaKeys.get(EncryptUtils.PRIVATE_KEY));

            RsaEncryptor encryptor = new RsaEncryptor(context);

            String original = "Hex 编码测试";
            String encrypted = encryptor.encrypt(original, EncodeType.HEX);
            String decrypted = encryptor.decrypt(encrypted);

            assertEquals(original, decrypted);
        }
    }

    @Nested
    @DisplayName("SM2 加密器测试")
    class Sm2EncryptorTest {

        @Test
        @DisplayName("SM2 加密器基本功能")
        void testBasicFunctionality() {
            EncryptContext context = new EncryptContext();
            context.setPublicKey(sm2Keys.get(EncryptUtils.PUBLIC_KEY));
            context.setPrivateKey(sm2Keys.get(EncryptUtils.PRIVATE_KEY));

            Sm2Encryptor encryptor = new Sm2Encryptor(context);

            assertEquals(AlgorithmType.SM2, encryptor.algorithm());

            String original = "SM2 国密加密器测试";
            String encrypted = encryptor.encrypt(original, EncodeType.BASE64);
            String decrypted = encryptor.decrypt(encrypted);

            assertEquals(original, decrypted);
        }

        @Test
        @DisplayName("SM2 加密器中文支持")
        void testChineseSupport() {
            EncryptContext context = new EncryptContext();
            context.setPublicKey(sm2Keys.get(EncryptUtils.PUBLIC_KEY));
            context.setPrivateKey(sm2Keys.get(EncryptUtils.PRIVATE_KEY));

            Sm2Encryptor encryptor = new Sm2Encryptor(context);

            String original = "你好，SM2国密算法！这是中文测试数据。";
            String encrypted = encryptor.encrypt(original, EncodeType.BASE64);
            String decrypted = encryptor.decrypt(encrypted);

            assertEquals(original, decrypted);
        }
    }

    @Nested
    @DisplayName("AES 加密器测试")
    class AesEncryptorTest {

        @Test
        @DisplayName("AES-256 加密器")
        void testAes256() {
            EncryptContext context = new EncryptContext();
            context.setPassword("12345678901234567890123456789012");  // 32位

            AesEncryptor encryptor = new AesEncryptor(context);

            assertEquals(AlgorithmType.AES, encryptor.algorithm());

            String original = "AES-256 对称加密测试";
            String encrypted = encryptor.encrypt(original, EncodeType.BASE64);
            String decrypted = encryptor.decrypt(encrypted);

            assertEquals(original, decrypted);
        }

        @Test
        @DisplayName("AES-128 加密器")
        void testAes128() {
            EncryptContext context = new EncryptContext();
            context.setPassword("1234567890123456");  // 16位

            AesEncryptor encryptor = new AesEncryptor(context);

            String original = "AES-128 测试";
            String encrypted = encryptor.encrypt(original, EncodeType.BASE64);
            String decrypted = encryptor.decrypt(encrypted);

            assertEquals(original, decrypted);
        }
    }

    @Nested
    @DisplayName("SM4 加密器测试")
    class Sm4EncryptorTest {

        @Test
        @DisplayName("SM4 加密器基本功能")
        void testBasicFunctionality() {
            EncryptContext context = new EncryptContext();
            context.setPassword("1234567890123456");  // 必须是16位

            Sm4Encryptor encryptor = new Sm4Encryptor(context);

            assertEquals(AlgorithmType.SM4, encryptor.algorithm());

            String original = "SM4 国密对称加密器测试";
            String encrypted = encryptor.encrypt(original, EncodeType.BASE64);
            String decrypted = encryptor.decrypt(encrypted);

            assertEquals(original, decrypted);
        }

        @Test
        @DisplayName("SM4 加密器 Hex 编码")
        void testHexEncoding() {
            EncryptContext context = new EncryptContext();
            context.setPassword("1234567890123456");

            Sm4Encryptor encryptor = new Sm4Encryptor(context);

            String original = "SM4 Hex 编码";
            String encrypted = encryptor.encrypt(original, EncodeType.HEX);
            String decrypted = encryptor.decrypt(encrypted);

            assertEquals(original, decrypted);
        }
    }

    @Nested
    @DisplayName("Base64 编码器测试")
    class Base64EncryptorTest {

        @Test
        @DisplayName("Base64 编解码器")
        void testBase64Encoder() {
            EncryptContext context = new EncryptContext();
            Base64Encryptor encoder = new Base64Encryptor(context);

            assertEquals(AlgorithmType.BASE64, encoder.algorithm());

            String original = "Base64 编码器测试";
            String encoded = encoder.encrypt(original, EncodeType.BASE64);
            String decoded = encoder.decrypt(encoded);

            assertEquals(original, decoded);
        }

        @Test
        @DisplayName("Base64 编码中文字符串")
        void testChineseString() {
            EncryptContext context = new EncryptContext();
            Base64Encryptor encoder = new Base64Encryptor(context);

            String original = "你好，世界！Base64编码。";
            String encoded = encoder.encrypt(original, EncodeType.HEX);  // 忽略HEX参数
            String decoded = encoder.decrypt(encoded);

            assertEquals(original, decoded);
        }
    }
}
