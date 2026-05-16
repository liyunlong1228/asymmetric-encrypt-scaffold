package com.scaffold.encrypt;

import cn.hutool.core.codec.Base64;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.crypto.SmUtil;
import cn.hutool.crypto.asymmetric.KeyType;
import cn.hutool.crypto.asymmetric.RSA;
import cn.hutool.crypto.asymmetric.SM2;

import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Map;

/**
 * 通用非对称加密工具类
 * <p>
 * 支持 RSA、SM2 等多种非对称加密算法，以及 AES、SM4 对称加密和 Base64、MD5、SHA256、SM3 哈希算法
 *
 * <h3>特性：</h3>
 * <ul>
 *     <li>支持 RSA 非对称加密（公钥加密，私钥解密）</li>
 *     <li>支持 SM2 国密非对称加密（公钥加密，私钥解密）</li>
 *     <li>支持 AES 对称加密（支持 16/24/32 位密钥）</li>
 *     <li>支持 SM4 国密对称加密（16 位密钥）</li>
 *     <li>支持 Base64 编解码</li>
 *     <li>支持 MD5、SHA256、SM3 哈希算法</li>
 * </ul>
 *
 * <h3>使用示例：</h3>
 * <pre>{@code
 * // 生成 RSA 密钥对
 * Map<String, String> rsaKeyPair = EncryptUtils.generateRsaKey();
 * String publicKey = rsaKeyPair.get("publicKey");
 * String privateKey = rsaKeyPair.get("privateKey");
 *
 * // 加密数据
 * String encrypted = EncryptUtils.encryptByRsa("敏感数据", publicKey);
 *
 * // 解密数据
 * String decrypted = EncryptUtils.decryptByRsa(encrypted, privateKey);
 * }</pre>
 *
 * @author Scaffold Team
 * @version 1.0.0
 * @since 2026-05-15
 */
public class EncryptUtils {

    /**
     * 公钥常量
     */
    public static final String PUBLIC_KEY = "publicKey";

    /**
     * 私钥常量
     */
    public static final String PRIVATE_KEY = "privateKey";

    private EncryptUtils() {
        throw new UnsupportedOperationException("工具类不允许实例化");
    }

    // ==================== Base64 编解码 ====================

    /**
     * Base64 加密（编码）
     *
     * @param data 待编码数据
     * @return Base64 编码后的字符串
     * @throws IllegalArgumentException 如果数据为空
     */
    public static String encryptByBase64(String data) {
        if (StrUtil.isBlank(data)) {
            throw new IllegalArgumentException("待编码数据不能为空");
        }
        return Base64.encode(data, StandardCharsets.UTF_8);
    }

    /**
     * Base64 解密（解码）
     *
     * @param data 待解码数据
     * @return 解码后的原始字符串
     * @throws IllegalArgumentException 如果数据为空
     */
    public static String decryptByBase64(String data) {
        if (StrUtil.isBlank(data)) {
            throw new IllegalArgumentException("待解码数据不能为空");
        }
        return Base64.decodeStr(data, StandardCharsets.UTF_8);
    }

    // ==================== AES 对称加密 ====================

    /**
     * AES 加密（Base64 编码输出）
     * <p>
     * 支持的密钥长度：16位（AES-128）、24位（AES-192）、32位（AES-256）
     *
     * @param data     待加密数据
     * @param password 密钥字符串（必须是 16/24/32 位）
     * @return Base64 编码的加密结果
     * @throws IllegalArgumentException 如果密钥或数据为空，或密钥长度不符合要求
     */
    public static String encryptByAes(String data, String password) {
        validateAesPassword(password);
        if (StrUtil.isBlank(data)) {
            throw new IllegalArgumentException("待加密数据不能为空");
        }
        return SecureUtil.aes(password.getBytes(StandardCharsets.UTF_8))
                .encryptBase64(data, StandardCharsets.UTF_8);
    }

    /**
     * AES 加密（Hex 编码输出）
     *
     * @param data     待加密数据
     * @param password 密钥字符串（必须是 16/24/32 位）
     * @return Hex 编码的加密结果
     * @throws IllegalArgumentException 如果密钥或数据为空，或密钥长度不符合要求
     */
    public static String encryptByAesHex(String data, String password) {
        validateAesPassword(password);
        if (StrUtil.isBlank(data)) {
            throw new IllegalArgumentException("待加密数据不能为空");
        }
        return SecureUtil.aes(password.getBytes(StandardCharsets.UTF_8))
                .encryptHex(data, StandardCharsets.UTF_8);
    }

    /**
     * AES 解密
     *
     * @param data     待解密数据（Base64 或 Hex 编码）
     * @param password 密钥字符串（必须是 16/24/32 位）
     * @return 解密后的原始字符串
     * @throws IllegalArgumentException 如果密钥或数据为空，或密钥长度不符合要求
     */
    public static String decryptByAes(String data, String password) {
        validateAesPassword(password);
        if (StrUtil.isBlank(data)) {
            throw new IllegalArgumentException("待解密数据不能为空");
        }
        return SecureUtil.aes(password.getBytes(StandardCharsets.UTF_8))
                .decryptStr(data, StandardCharsets.UTF_8);
    }

    /**
     * 校验 AES 密钥合法性
     *
     * @param password 密钥
     * @throws IllegalArgumentException 如果密钥不合法
     */
    private static void validateAesPassword(String password) {
        if (StrUtil.isBlank(password)) {
            throw new IllegalArgumentException("AES 密钥不能为空");
        }
        int[] validLengths = {16, 24, 32};
        if (!ArrayUtil.contains(validLengths, password.length())) {
            throw new IllegalArgumentException(
                    "AES 密钥长度必须为 16 位（AES-128）、24 位（AES-192）或 32 位（AES-256），当前长度：" + password.length()
            );
        }
    }

    // ==================== SM4 国密对称加密 ====================

    /**
     * SM4 加密（Base64 编码输出）
     * <p>
     * 国密对称加密算法，密钥长度固定为 16 位
     *
     * @param data     待加密数据
     * @param password 密钥字符串（必须为 16 位）
     * @return Base64 编码的加密结果
     * @throws IllegalArgumentException 如果密钥或数据为空，或密钥长度不是 16 位
     */
    public static String encryptBySm4(String data, String password) {
        validateSm4Password(password);
        if (StrUtil.isBlank(data)) {
            throw new IllegalArgumentException("待加密数据不能为空");
        }
        return SmUtil.sm4(password.getBytes(StandardCharsets.UTF_8))
                .encryptBase64(data, StandardCharsets.UTF_8);
    }

    /**
     * SM4 加密（Hex 编码输出）
     *
     * @param data     待加密数据
     * @param password 密钥字符串（必须为 16 位）
     * @return Hex 编码的加密结果
     * @throws IllegalArgumentException 如果密钥或数据为空，或密钥长度不是 16 位
     */
    public static String encryptBySm4Hex(String data, String password) {
        validateSm4Password(password);
        if (StrUtil.isBlank(data)) {
            throw new IllegalArgumentException("待加密数据不能为空");
        }
        return SmUtil.sm4(password.getBytes(StandardCharsets.UTF_8))
                .encryptHex(data, StandardCharsets.UTF_8);
    }

    /**
     * SM4 解密
     *
     * @param data     待解密数据（Base64 或 Hex 编码）
     * @param password 密钥字符串（必须为 16 位）
     * @return 解密后的原始字符串
     * @throws IllegalArgumentException 如果密钥或数据为空，或密钥长度不是 16 位
     */
    public static String decryptBySm4(String data, String password) {
        validateSm4Password(password);
        if (StrUtil.isBlank(data)) {
            throw new IllegalArgumentException("待解密数据不能为空");
        }
        return SmUtil.sm4(password.getBytes(StandardCharsets.UTF_8))
                .decryptStr(data, StandardCharsets.UTF_8);
    }

    /**
     * 校验 SM4 密钥合法性
     *
     * @param password 密钥
     * @throws IllegalArgumentException 如果密钥不合法
     */
    private static void validateSm4Password(String password) {
        if (StrUtil.isBlank(password)) {
            throw new IllegalArgumentException("SM4 密钥不能为空");
        }
        if (password.length() != 16) {
            throw new IllegalArgumentException(
                    "SM4 密钥长度必须为 16 位，当前长度：" + password.length()
            );
        }
    }

    // ==================== SM2 国密非对称加密 ====================

    /**
     * 生成 SM2 密钥对
     *
     * @return 包含 publicKey 和 privateKey 的 Map
     */
    public static Map<String, String> generateSm2Key() {
        Map<String, String> keyMap = new HashMap<>(2);
        SM2 sm2 = SmUtil.sm2();
        keyMap.put(PUBLIC_KEY, sm2.getPublicKeyBase64());
        keyMap.put(PRIVATE_KEY, sm2.getPrivateKeyBase64());
        return keyMap;
    }

    /**
     * SM2 公钥加密（Base64 编码输出）
     *
     * @param data      待加密数据
     * @param publicKey 公钥（Base64 编码）
     * @return Base64 编码的加密结果
     * @throws IllegalArgumentException 如果数据或公钥为空
     */
    public static String encryptBySm2(String data, String publicKey) {
        if (StrUtil.isBlank(data)) {
            throw new IllegalArgumentException("待加密数据不能为空");
        }
        if (StrUtil.isBlank(publicKey)) {
            throw new IllegalArgumentException("SM2 公钥不能为空");
        }
        SM2 sm2 = SmUtil.sm2(null, publicKey);
        return sm2.encryptBase64(data, StandardCharsets.UTF_8, KeyType.PublicKey);
    }

    /**
     * SM2 公钥加密（Hex 编码输出）
     *
     * @param data      待加密数据
     * @param publicKey 公钥（Base64 编码）
     * @return Hex 编码的加密结果
     * @throws IllegalArgumentException 如果数据或公钥为空
     */
    public static String encryptBySm2Hex(String data, String publicKey) {
        if (StrUtil.isBlank(data)) {
            throw new IllegalArgumentException("待加密数据不能为空");
        }
        if (StrUtil.isBlank(publicKey)) {
            throw new IllegalArgumentException("SM2 公钥不能为空");
        }
        SM2 sm2 = SmUtil.sm2(null, publicKey);
        return sm2.encryptHex(data, StandardCharsets.UTF_8, KeyType.PublicKey);
    }

    /**
     * SM2 私钥解密
     *
     * @param data       待解密数据（Base64 或 Hex 编码）
     * @param privateKey 私钥（Base64 编码）
     * @return 解密后的原始字符串
     * @throws IllegalArgumentException 如果数据或私钥为空
     */
    public static String decryptBySm2(String data, String privateKey) {
        if (StrUtil.isBlank(data)) {
            throw new IllegalArgumentException("待解密数据不能为空");
        }
        if (StrUtil.isBlank(privateKey)) {
            throw new IllegalArgumentException("SM2 私钥不能为空");
        }
        SM2 sm2 = SmUtil.sm2(privateKey, null);
        return sm2.decryptStr(data, KeyType.PrivateKey, StandardCharsets.UTF_8);
    }

    // ==================== RSA 非对称加密 ====================

    /**
     * 生成 RSA 密钥对（默认 2048 位）
     *
     * @return 包含 publicKey 和 privateKey 的 Map
     */
    public static Map<String, String> generateRsaKey() {
        return generateRsaKey(2048);
    }

    /**
     * 生成指定长度的 RSA 密钥对
     *
     * @param keySize 密钥位数（推荐 2048 或 4096）
     * @return 包含 publicKey 和 privateKey 的 Map
     * @throws IllegalArgumentException 如果 keySize 不是有效值
     */
    public static Map<String, String> generateRsaKey(int keySize) {
        if (keySize != 1024 && keySize != 2048 && keySize != 4096) {
            throw new IllegalArgumentException("RSA 密钥长度必须为 1024、2048 或 4096 位");
        }
        Map<String, String> keyMap = new HashMap<>(2);
        RSA rsa = SecureUtil.rsa(keySize);
        keyMap.put(PUBLIC_KEY, rsa.getPublicKeyBase64());
        keyMap.put(PRIVATE_KEY, rsa.getPrivateKeyBase64());
        return keyMap;
    }

    /**
     * RSA 公钥加密（Base64 编码输出）
     *
     * @param data      待加密数据
     * @param publicKey 公钥（Base64 编码）
     * @return Base64 编码的加密结果
     * @throws IllegalArgumentException 如果数据或公钥为空
     */
    public static String encryptByRsa(String data, String publicKey) {
        if (StrUtil.isBlank(data)) {
            throw new IllegalArgumentException("待加密数据不能为空");
        }
        if (StrUtil.isBlank(publicKey)) {
            throw new IllegalArgumentException("RSA 公钥不能为空");
        }
        RSA rsa = SecureUtil.rsa(null, publicKey);
        return rsa.encryptBase64(data, StandardCharsets.UTF_8, KeyType.PublicKey);
    }

    /**
     * RSA 公钥加密（Hex 编码输出）
     *
     * @param data      待加密数据
     * @param publicKey 公钥（Base64 编码）
     * @return Hex 编码的加密结果
     * @throws IllegalArgumentException 如果数据或公钥为空
     */
    public static String encryptByRsaHex(String data, String publicKey) {
        if (StrUtil.isBlank(data)) {
            throw new IllegalArgumentException("待加密数据不能为空");
        }
        if (StrUtil.isBlank(publicKey)) {
            throw new IllegalArgumentException("RSA 公钥不能为空");
        }
        RSA rsa = SecureUtil.rsa(null, publicKey);
        return rsa.encryptHex(data, StandardCharsets.UTF_8, KeyType.PublicKey);
    }

    /**
     * RSA 私钥解密
     *
     * @param data       待解密数据（Base64 或 Hex 编码）
     * @param privateKey 私钥（Base64 编码）
     * @return 解密后的原始字符串
     * @throws IllegalArgumentException 如果数据或私钥为空
     */
    public static String decryptByRsa(String data, String privateKey) {
        if (StrUtil.isBlank(data)) {
            throw new IllegalArgumentException("待解密数据不能为空");
        }
        if (StrUtil.isBlank(privateKey)) {
            throw new IllegalArgumentException("RSA 私钥不能为空");
        }
        RSA rsa = SecureUtil.rsa(privateKey, null);
        return rsa.decryptStr(data, KeyType.PrivateKey, StandardCharsets.UTF_8);
    }

    // ==================== 哈希算法 ====================

    /**
     * MD5 哈希（不可逆）
     *
     * @param data 待哈希数据
     * @return MD5 哈希值（32位十六进制字符串）
     * @throws IllegalArgumentException 如果数据为空
     */
    public static String encryptByMd5(String data) {
        if (StrUtil.isBlank(data)) {
            throw new IllegalArgumentException("待哈希数据不能为空");
        }
        return SecureUtil.md5(data);
    }

    /**
     * SHA-256 哈希（不可逆）
     *
     * @param data 待哈希数据
     * @return SHA-256 哈希值（64位十六进制字符串）
     * @throws IllegalArgumentException 如果数据为空
     */
    public static String encryptBySha256(String data) {
        if (StrUtil.isBlank(data)) {
            throw new IllegalArgumentException("待哈希数据不能为空");
        }
        return SecureUtil.sha256(data);
    }

    /**
     * SM3 国密哈希（不可逆）
     *
     * @param data 待哈希数据
     * @return SM3 哈希值（64位十六进制字符串）
     * @throws IllegalArgumentException 如果数据为空
     */
    public static String encryptBySm3(String data) {
        if (StrUtil.isBlank(data)) {
            throw new IllegalArgumentException("待哈希数据不能为空");
        }
        return SmUtil.sm3(data);
    }

    // ==================== 工具方法 ====================

    /**
     * 生成随机 AES 密钥
     *
     * @param keyLength 密钥长度（16、24 或 32）
     * @return 随机生成的密钥字符串
     * @throws IllegalArgumentException 如果 keyLength 不合法
     */
    public static String generateAesKey(int keyLength) {
        if (!ArrayUtil.contains(new int[]{16, 24, 32}, keyLength)) {
            throw new IllegalArgumentException("AES 密钥长度必须为 16、24 或 32");
        }
        byte[] bytes = new byte[keyLength];
        new SecureRandom().nextBytes(bytes);
        return Base64.encode(bytes);
    }

    /**
     * 生成随机 SM4 密钥（16位）
     *
     * @return 随机生成的 16 位密钥字符串
     */
    public static String generateSm4Key() {
        byte[] bytes = new byte[16];
        new SecureRandom().nextBytes(bytes);
        return Base64.encode(bytes);
    }
}
