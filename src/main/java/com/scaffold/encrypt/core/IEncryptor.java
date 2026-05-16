package com.scaffold.encrypt.core;

/**
 * 加密器接口
 * <p>
 * 定义加密器的标准行为，所有具体的加密算法实现都需要实现此接口
 *
 * <h3>设计原则：</h3>
 * <ul>
 *     <li>策略模式：通过接口抽象不同的加密算法</li>
 *     <li>开闭原则：新增算法只需新增实现类，无需修改现有代码</li>
 *     <li>单一职责：每个实现类只负责一种算法的加解密</li>
 * </ul>
 *
 * @author Scaffold Team
 * @version 1.0.0
 * @since 2026-05-15
 */
public interface IEncryptor {

    /**
     * 获取当前加密算法类型
     *
     * @return 算法类型枚举
     */
    AlgorithmType algorithm();

    /**
     * 加密数据
     *
     * @param value      待加密的原始字符串
     * @param encodeType 加密后的编码格式（Base64 或 Hex）
     * @return 加密后的字符串
     * @throws EncryptException 加密过程中的异常
     */
    String encrypt(String value, EncodeType encodeType);

    /**
     * 解密数据
     *
     * @param value 待解密的字符串（Base64 或 Hex 编码）
     * @return 解密后的原始字符串
     * @throws EncryptException 解密过程中的异常
     */
    String decrypt(String value);
}
