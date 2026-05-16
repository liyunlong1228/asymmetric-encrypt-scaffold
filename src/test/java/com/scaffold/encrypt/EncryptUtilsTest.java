package com.scaffold.encrypt;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * EncryptUtils 工具类测试
 *
 * @author Test
 */
@DisplayName("EncryptUtils 工具类测试")
class EncryptUtilsTest {

    private static Map<String, String> rsaKeys;
    private static Map<String, String> sm2Keys;

    @BeforeAll
    static void setUp() {
        rsaKeys = EncryptUtils.generateRsaKey(2048);
        sm2Keys = EncryptUtils.generateSm2Key();
        System.out.println("✅ 测试环境初始化完成");
    }

    @Nested
    @DisplayName("RSA 非对称加密测试")
    class RsaTests {

        @Test
        @DisplayName("生成 RSA 密钥对")
        void testGenerateRsaKey() {
            Map<String, String> keys = EncryptUtils.generateRsaKey();
            
            assertNotNull(keys);
            assertTrue(keys.containsKey(EncryptUtils.PUBLIC_KEY));
            assertTrue(keys.containsKey(EncryptUtils.PRIVATE_KEY));
            assertNotNull(keys.get(EncryptUtils.PUBLIC_KEY));
            assertNotNull(keys.get(EncryptUtils.PRIVATE_KEY));
            
            System.out.println("✓ RSA 密钥对生成成功");
        }

        @Test
        @DisplayName("生成指定位数的 RSA 密钥对")
        void testGenerateRsaKeyWithSize() {
            assertDoesNotThrow(() -> EncryptUtils.generateRsaKey(1024));
            assertDoesNotThrow(() -> EncryptUtils.generateRsaKey(2048));
            assertDoesNotThrow(() -> EncryptUtils.generateRsaKey(4096));
            
            // 无效的密钥长度应该抛出异常
            assertThrows(IllegalArgumentException.class, () -> EncryptUtils.generateRsaKey(512));
            assertThrows(IllegalArgumentException.class, () -> EncryptUtils.generateRsaKey(0));
            
            System.out.println("✓ RSA 密钥长度校验通过");
        }

        @Test
        @DisplayName("RSA 加密解密 (Base64 编码)")
        void testRsaBase64() {
            String original = "Hello, RSA Encryption!";
            
            String encrypted = EncryptUtils.encryptByRsa(original, rsaKeys.get(EncryptUtils.PUBLIC_KEY));
            String decrypted = EncryptUtils.decryptByRsa(encrypted, rsaKeys.get(EncryptUtils.PRIVATE_KEY));
            
            assertEquals(original, decrypted);
            System.out.println("✓ RSA Base64 加解密成功: " + original);
        }

        @Test
        @DisplayName("RSA 加密解密 (Hex 编码)")
        void testRsaHex() {
            String original = "Hello, RSA Hex!";
            
            String encrypted = EncryptUtils.encryptByRsaHex(original, rsaKeys.get(EncryptUtils.PUBLIC_KEY));
            String decrypted = EncryptUtils.decryptByRsa(encrypted, rsaKeys.get(EncryptUtils.PRIVATE_KEY));
            
            assertEquals(original, decrypted);
            System.out.println("✓ RSA Hex 加解密成功: " + original);
        }

        @Test
        @DisplayName("RSA 公钥为空时应抛异常")
        void testRsaEmptyPublicKey() {
            assertThrows(IllegalArgumentException.class,
                () -> EncryptUtils.encryptByRsa("data", ""));
            assertThrows(IllegalArgumentException.class,
                () -> EncryptUtils.encryptByRsa("data", null));
                
            System.out.println("✓ RSA 空公钥异常校验通过");
        }

        @Test
        @DisplayName("RSA 私钥为空时应抛异常")
        void testRsaEmptyPrivateKey() {
            assertThrows(IllegalArgumentException.class,
                () -> EncryptUtils.decryptByRsa("data", ""));
            assertThrows(IllegalArgumentException.class,
                () -> EncryptUtils.decryptByRsa("data", null));
                
            System.out.println("✓ RSA 空私钥异常校验通过");
        }
    }

    @Nested
    @DisplayName("SM2 国密非对称加密测试")
    class Sm2Tests {

        @Test
        @DisplayName("生成 SM2 密钥对")
        void testGenerateSm2Key() {
            Map<String, String> keys = EncryptUtils.generateSm2Key();
            
            assertNotNull(keys);
            assertTrue(keys.containsKey(EncryptUtils.PUBLIC_KEY));
            assertTrue(keys.containsKey(EncryptUtils.PRIVATE_KEY));
            
            System.out.println("✓ SM2 密钥对生成成功");
        }

        @Test
        @DisplayName("SM2 加密解密 (Base64 编码)")
        void testSm2Base64() {
            String original = "Hello, SM2 国密加密!";
            
            String encrypted = EncryptUtils.encryptBySm2(original, sm2Keys.get(EncryptUtils.PUBLIC_KEY));
            String decrypted = EncryptUtils.decryptBySm2(encrypted, sm2Keys.get(EncryptUtils.PRIVATE_KEY));
            
            assertEquals(original, decrypted);
            System.out.println("✓ SM2 Base64 加解密成功: " + original);
        }

        @Test
        @DisplayName("SM2 加密解密 (Hex 编码)")
        void testSm2Hex() {
            String original = "Hello, SM2 Hex!";
            
            String encrypted = EncryptUtils.encryptBySm2Hex(original, sm2Keys.get(EncryptUtils.PUBLIC_KEY));
            String decrypted = EncryptUtils.decryptBySm2(encrypted, sm2Keys.get(EncryptUtils.PRIVATE_KEY));
            
            assertEquals(original, decrypted);
            System.out.println("✓ SM2 Hex 加解密成功: " + original);
        }

        @Test
        @DisplayName("SM2 中文加解密")
        void testSm2Chinese() {
            String original = "你好，SM2国密算法！这是中文测试。";
            
            String encrypted = EncryptUtils.encryptBySm2(original, sm2Keys.get(EncryptUtils.PUBLIC_KEY));
            String decrypted = EncryptUtils.decryptBySm2(encrypted, sm2Keys.get(EncryptUtils.PRIVATE_KEY));
            
            assertEquals(original, decrypted);
            System.out.println("✓ SM2 中文加解密成功");
        }
    }

    @Nested
    @DisplayName("AES 对称加密测试")
    class AesTests {

        @Test
        @DisplayName("AES-128 加密解密")
        void testAes128() {
            String password = "1234567890123456";  // 16位
            String original = "AES-128 测试数据";
            
            String encrypted = EncryptUtils.encryptByAes(original, password);
            String decrypted = EncryptUtils.decryptByAes(encrypted, password);
            
            assertEquals(original, decrypted);
            System.out.println("✓ AES-128 加解密成功");
        }

        @Test
        @DisplayName("AES-192 加密解密")
        void testAes192() {
            String password = "123456789012345678901234";  // 24位
            String original = "AES-192 测试数据";
            
            String encrypted = EncryptUtils.encryptByAes(original, password);
            String decrypted = EncryptUtils.decryptByAes(encrypted, password);
            
            assertEquals(original, decrypted);
            System.out.println("✓ AES-192 加解密成功");
        }

        @Test
        @DisplayName("AES-256 加密解密")
        void testAes256() {
            String password = "12345678901234567890123456789012";  // 32位
            String original = "AES-256 测试数据";
            
            String encrypted = EncryptUtils.encryptByAes(original, password);
            String decrypted = EncryptUtils.decryptByAes(encrypted, password);
            
            assertEquals(original, decrypted);
            System.out.println("✓ AES-256 加解密成功");
        }

        @Test
        @DisplayName("AES Hex 编码加解密")
        void testAesHex() {
            String password = "1234567890123456";  // 16位
            String original = "AES Hex 编码测试";
            
            String encrypted = EncryptUtils.encryptByAesHex(original, password);
            String decrypted = EncryptUtils.decryptByAes(encrypted, password);
            
            assertEquals(original, decrypted);
            System.out.println("✓ AES Hex 加解密成功");
        }

        @Test
        @DisplayName("AES 非法密钥长度应抛异常")
        void testAesInvalidPassword() {
            // 太短
            assertThrows(IllegalArgumentException.class,
                () -> EncryptUtils.encryptByAes("data", "123"));
            // 不支持的长度
            assertThrows(IllegalArgumentException.class,
                () -> EncryptUtils.encryptByAes("data", "12345678901234"));  // 14位
                
            System.out.println("✓ AES 密钥长度校验通过");
        }
    }

    @Nested
    @DisplayName("SM4 国密对称加密测试")
    class Sm4Tests {

        @Test
        @DisplayName("SM4 加密解密 (Base64)")
        void testSm4Base64() {
            String password = "1234567890123456";  // 必须是16位
            String original = "SM4 国密对称加密测试";
            
            String encrypted = EncryptUtils.encryptBySm4(original, password);
            String decrypted = EncryptUtils.decryptBySm4(encrypted, password);
            
            assertEquals(original, decrypted);
            System.out.println("✓ SM4 Base64 加解密成功");
        }

        @Test
        @DisplayName("SM4 加密解密 (Hex)")
        void testSm4Hex() {
            String password = "1234567890123456";  // 必须是16位
            String original = "SM4 Hex 编码测试";
            
            String encrypted = EncryptUtils.encryptBySm4Hex(original, password);
            String decrypted = EncryptUtils.decryptBySm4(encrypted, password);
            
            assertEquals(original, decrypted);
            System.out.println("✓ SM4 Hex 加解密成功");
        }

        @Test
        @DisplayName("SM4 中文加解密")
        void testSm4Chinese() {
            String password = "1234567890123456";
            String original = "你好，SM4国密算法！";
            
            String encrypted = EncryptUtils.encryptBySm4(original, password);
            String decrypted = EncryptUtils.decryptBySm4(encrypted, password);
            
            assertEquals(original, decrypted);
            System.out.println("✓ SM4 中文加解密成功");
        }

        @Test
        @DisplayName("SM4 非法密钥长度应抛异常")
        void testSm4InvalidPassword() {
            assertThrows(IllegalArgumentException.class,
                () -> EncryptUtils.encryptBySm4("data", "123"));  // 太短
            assertThrows(IllegalArgumentException.class,
                () -> EncryptUtils.encryptBySm4("data", "12345678901234567"));  // 17位
                
            System.out.println("✓ SM4 密钥长度校验通过");
        }
    }

    @Nested
    @DisplayName("Base64 编解码测试")
    class Base64Tests {

        @Test
        @DisplayName("Base64 编解码")
        void testBase64() {
            String original = "Hello, Base64 Encoding!";
            
            String encoded = EncryptUtils.encryptByBase64(original);
            String decoded = EncryptUtils.decryptByBase64(encoded);
            
            assertEquals(original, decoded);
            System.out.println("✓ Base64 编解码成功: " + original);
        }

        @Test
        @DisplayName("Base64 编码中文字符串")
        void testBase64Chinese() {
            String original = "你好，世界！Base64编码测试。";
            
            String encoded = EncryptUtils.encryptByBase64(original);
            String decoded = EncryptUtils.decryptByBase64(encoded);
            
            assertEquals(original, decoded);
            System.out.println("✓ Base64 中文编解码成功");
        }
    }

    @Nested
    @DisplayName("哈希函数测试")
    class HashTests {

        @Test
        @DisplayName("MD5 哈希")
        void testMd5() {
            String data = "test data";
            String hash = EncryptUtils.encryptByMd5(data);
            
            assertNotNull(hash);
            assertEquals(32, hash.length());  // MD5 输出32个字符
            System.out.println("✓ MD5 哈希成功: " + hash);
        }

        @Test
        @DisplayName("SHA-256 哈希")
        void testSha256() {
            String data = "test data";
            String hash = EncryptUtils.encryptBySha256(data);
            
            assertNotNull(hash);
            assertEquals(64, hash.length());  // SHA-256 输出64个字符
            System.out.println("✓ SHA-256 哈希成功: " + hash);
        }

        @Test
        @DisplayName("SM3 国密哈希")
        void testSm3() {
            String data = "test data";
            String hash = EncryptUtils.encryptBySm3(data);
            
            assertNotNull(hash);
            assertEquals(64, hash.length());  // SM3 输出64个字符
            System.out.println("✓ SM3 哈希成功: " + hash);
        }

        @Test
        @DisplayName("相同输入产生相同哈希值")
        void testHashConsistency() {
            String data = "consistent input";
            
            String md51 = EncryptUtils.encryptByMd5(data);
            String md52 = EncryptUtils.encryptByMd5(data);
            assertEquals(md51, md52);
            
            String sha1 = EncryptUtils.encryptBySha256(data);
            String sha2 = EncryptUtils.encryptBySha256(data);
            assertEquals(sha1, sha2);
            
            System.out.println("✓ 哈希一致性验证通过");
        }
    }

    @Nested
    @DisplayName("工具方法测试")
    class UtilityTests {

        @Test
        @DisplayName("生成随机 AES 密钥")
        void testGenerateAesKey() {
            String key16 = EncryptUtils.generateAesKey(16);
            String key24 = EncryptUtils.generateAesKey(24);
            String key32 = EncryptUtils.generateAesKey(32);
            
            assertNotNull(key16);
            assertNotNull(key24);
            assertNotNull(key32);
            
            // 不同调用应产生不同的密钥
            String anotherKey = EncryptUtils.generateAesKey(16);
            assertNotEquals(key16, anotherKey);
            
            System.out.println("✓ AES 密钥生成成功");
        }

        @Test
        @DisplayName("生成随机 SM4 密钥")
        void testGenerateSm4Key() {
            String key = EncryptUtils.generateSm4Key();
            
            assertNotNull(key);
            
            // 不同调用应产生不同的密钥
            String anotherKey = EncryptUtils.generateSm4Key();
            assertNotEquals(key, anotherKey);
            
            System.out.println("✓ SM4 密钥生成成功");
        }

        @Test
        @DisplayName("空数据输入应抛异常")
        void testNullInput() {
            assertThrows(IllegalArgumentException.class,
                () -> EncryptUtils.encryptByRsa(null, "key"));
            assertThrows(IllegalArgumentException.class,
                () -> EncryptUtils.encryptByAes(null, "password"));
            assertThrows(IllegalArgumentException.class,
                () -> EncryptUtils.encryptByMd5(null));
                
            System.out.println("✓ 空输入异常校验通过");
        }
    }
}
