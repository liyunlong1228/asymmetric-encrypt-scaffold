package com.scaffold.encrypt.example;

import com.scaffold.encrypt.EncryptUtils;
import com.scaffold.encrypt.core.*;
import com.scaffold.encrypt.factory.EncryptorFactory;
import com.scaffold.encrypt.enumd.AlgorithmType;
import com.scaffold.encrypt.enumd.EncodeType;

import java.util.Map;

/**
 * 加密脚手架使用示例
 * <p>
 * 演示各种加密算法的基本用法
 *
 * @author Scaffold Team
 */
public class EncryptExample {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  非对称加密脚手架使用示例");
        System.out.println("========================================\n");

        example1_RsaEncrypt();
        example2_Sm2Encrypt();
        example3_AesEncrypt();
        example4_Sm4Encrypt();
        example5_Base64Encode();
        example6_HashFunctions();
        example7_EncryptorInterface();
        example8_HybridEncryption();
    }

    /**
     * 示例1: RSA 非对称加密
     */
    private static void example1_RsaEncrypt() {
        System.out.println("【示例1】RSA 非对称加密");
        System.out.println("-".repeat(50));

        // 生成密钥对
        Map<String, String> rsaKeyPair = EncryptUtils.generateRsaKey(2048);
        String publicKey = rsaKeyPair.get(EncryptUtils.PUBLIC_KEY);
        String privateKey = rsaKeyPair.get(EncryptUtils.PRIVATE_KEY);

        String originalData = "Hello, RSA Encryption!";
        System.out.println("原始数据: " + originalData);

        // 公钥加密
        String encrypted = EncryptUtils.encryptByRsa(originalData, publicKey);
        System.out.println("加密后 (Base64): " + encrypted);

        // 私钥解密
        String decrypted = EncryptUtils.decryptByRsa(encrypted, privateKey);
        System.out.println("解密后: " + decrypted);
        System.out.println("验证: " + originalData.equals(decrypted));
        System.out.println();
    }

    /**
     * 示例2: SM2 国密非对称加密
     */
    private static void example2_Sm2Encrypt() {
        System.out.println("【示例2】SM2 国密非对称加密");
        System.out.println("-".repeat(50));

        // 生成密钥对
        Map<String, String> sm2KeyPair = EncryptUtils.generateSm2Key();
        String publicKey = sm2KeyPair.get(EncryptUtils.PUBLIC_KEY);
        String privateKey = sm2KeyPair.get(EncryptUtils.PRIVATE_KEY);

        String originalData = "Hello, SM2 Encryption!";
        System.out.println("原始数据: " + originalData);

        // 公钥加密 (Hex 编码)
        String encryptedHex = EncryptUtils.encryptBySm2Hex(originalData, publicKey);
        System.out.println("加密后 (Hex): " + encryptedHex);

        // 私钥解密
        String decrypted = EncryptUtils.decryptBySm2(encryptedHex, privateKey);
        System.out.println("解密后: " + decrypted);
        System.out.println("验证: " + originalData.equals(decrypted));
        System.out.println();
    }

    /**
     * 示例3: AES 对称加密
     */
    private static void example3_AesEncrypt() {
        System.out.println("【示例3】AES 对称加密 (AES-256)");
        System.out.println("-".repeat(50));

        String password = "12345678901234567890123456789012";  // 32位密钥
        String originalData = "Hello, AES-256 Encryption!";
        System.out.println("原始数据: " + originalData);
        System.out.println("密钥长度: " + password.length() + " 位");

        // 加密
        String encrypted = EncryptUtils.encryptByAes(originalData, password);
        System.out.println("加密后 (Base64): " + encrypted);

        // 解密
        String decrypted = EncryptUtils.decryptByAes(encrypted, password);
        System.out.println("解密后: " + decrypted);
        System.out.println("验证: " + originalData.equals(decrypted));
        System.out.println();
    }

    /**
     * 示例4: SM4 国密对称加密
     */
    private static void example4_Sm4Encrypt() {
        System.out.println("【示例4】SM4 国密对称加密");
        System.out.println("-".repeat(50));

        String password = "1234567890123456";  // 16位密钥
        String originalData = "Hello, SM4 Encryption!";
        System.out.println("原始数据: " + originalData);
        System.out.println("密钥长度: " + password.length() + " 位");

        // 加密
        String encrypted = EncryptUtils.encryptBySm4(originalData, password);
        System.out.println("加密后 (Base64): " + encrypted);

        // 解密
        String decrypted = EncryptUtils.decryptBySm4(encrypted, password);
        System.out.println("解密后: " + decrypted);
        System.out.println("验证: " + originalData.equals(decrypted));
        System.out.println();
    }

    /**
     * 示例5: Base64 编解码
     */
    private static void example5_Base64Encode() {
        System.out.println("【示例5】Base64 编解码");
        System.out.println("-".repeat(50));

        String originalData = "Hello, Base64 Encoding!";
        System.out.println("原始数据: " + originalData);

        // 编码
        String encoded = EncryptUtils.encryptByBase64(originalData);
        System.out.println("编码后: " + encoded);

        // 解码
        String decoded = EncryptUtils.decryptByBase64(encoded);
        System.out.println("解码后: " + decoded);
        System.out.println("验证: " + originalData.equals(decoded));
        System.out.println();
    }

    /**
     * 示例6: 哈希函数（不可逆）
     */
    private static void example6_HashFunctions() {
        System.out.println("【示例6】哈希函数（不可逆）");
        System.out.println("-".repeat(50));

        String data = "Hello, Hash Functions!";

        // MD5
        String md5Hash = EncryptUtils.encryptByMd5(data);
        System.out.println("MD5 哈希 (" + md5Hash.length() + "位): " + md5Hash);

        // SHA-256
        String sha256Hash = EncryptUtils.encryptBySha256(data);
        System.out.println("SHA-256 哈希 (" + sha256Hash.length() + "位): " + sha256Hash);

        // SM3
        String sm3Hash = EncryptUtils.encryptBySm3(data);
        System.out.println("SM3 哈希 (" + sm3Hash.length() + "位): " + sm3Hash);
        System.out.println();
    }

    /**
     * 示例7: 使用加密器接口（面向对象风格）
     */
    private static void example7_EncryptorInterface() {
        System.out.println("【示例7】使用加密器接口（策略模式）");
        System.out.println("-".repeat(50));

        // 创建上下文
        EncryptContext context = new EncryptContext();
        context.setPublicKey(EncryptUtils.generateRsaKey().get(EncryptUtils.PUBLIC_KEY));
        context.setPrivateKey(EncryptUtils.generateRsaKey().get(EncryptUtils.PRIVATE_KEY));

        // 通过工厂创建加密器
        IEncryptor encryptor = EncryptorFactory.create(AlgorithmType.RSA, context);
        System.out.println("算法类型: " + encryptor.algorithm());

        String data = "使用接口加密";
        String encrypted = encryptor.encrypt(data, EncodeType.BASE64);
        System.out.println("加密后: " + encrypted);

        String decrypted = encryptor.decrypt(encrypted);
        System.out.println("解密后: " + decrypted);
        System.out.println("验证: " + data.equals(decrypted));
        System.out.println();
    }

    /**
     * 示例8: 混合加密（RSA + AES）
     */
    private static void example8_HybridEncryption() {
        System.out.println("【示例8】混合加密（RSA + AES）");
        System.out.println("-".repeat(50));

        // 生成 RSA 密钥对
        Map<String, String> rsaKeys = EncryptUtils.generateRsaKey();
        String rsaPublicKey = rsaKeys.get(EncryptUtils.PUBLIC_KEY);
        String rsaPrivateKey = rsaKeys.get(EncryptUtils.PRIVATE_KEY);

        String longData = "这是一段很长的敏感数据，可能包含用户信息、密码、银行卡号等。" +
                "如果直接用 RSA 加密可能会超出长度限制，所以先使用 AES 加密数据，" +
                "然后用 RSA 加密 AES 密钥，这样既安全又高效！";

        System.out.println("原始数据长度: " + longData.length() + " 字符");

        // 步骤1: 生成随机 AES 密钥
        String aesKey = EncryptUtils.generateAesKey(16);  // AES-128
        System.out.println("生成的 AES 密钥: " + aesKey.substring(0, 20) + "...");

        // 步骤2: 用 AES 加密数据
        String encryptedData = EncryptUtils.encryptByAes(longData, aesKey);
        System.out.println("AES 加密后的数据: " + encryptedData.substring(0, 30) + "...");

        // 步骤3: 用 RSA 公钥加密 AES 密钥
        String encryptedAesKey = EncryptUtils.encryptByRsa(aesKey, rsaPublicKey);
        System.out.println("RSA 加密后的 AES 密钥: " + encryptedAesKey);

        // ===== 模拟传输过程 =====
        System.out.println("\n--- 模拟网络传输 ---");
        System.out.println("发送方传输:");
        System.out.println("  [加密的 AES 密钥]: " + encryptedAesKey);
        System.out.println("  [加密的数据]: " + encryptedData.substring(0, 30) + "...");

        // ===== 接收方解密 =====
        System.out.println("\n--- 接收方解密 ---");

        // 步骤4: 用 RSA 私钥解密得到 AES 密钥
        String decryptedAesKey = EncryptUtils.decryptByRsa(encryptedAesKey, rsaPrivateKey);
        System.out.println("解密得到的 AES 密钥: " + decryptedAesKey.equals(aesKey) ? "✓ 正确" : "✗ 错误");

        // 步骤5: 用 AES 密钥解密数据
        String decryptedData = EncryptUtils.decryptByAes(encryptedData, decryptedAesKey);
        System.out.println("解密后的数据: " + decryptedData);
        System.out.println("验证: " + longData.equals(decryptedData) ? "✓ 成功" : "✗ 失败");
        System.out.println();
    }
}
