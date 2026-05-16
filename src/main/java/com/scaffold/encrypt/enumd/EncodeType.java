package com.scaffold.encrypt.enumd;

/**
 * 编码类型枚举
 * <p>
 * 定义加密后的数据编码格式
 *
 * @author Scaffold Team
 * @version 1.0.0
 * @since 2026-05-15
 */
public enum EncodeType {

    /**
     * 默认编码（根据配置决定）
     */
    DEFAULT,

    /**
     * Base64 编码
     * <p>
     * 使用 A-Z、a-z、0-9、+、/ 和 = 共 65 个字符进行编码
     * 编码后体积约为原始数据的 4/3 倍
     * 适合在文本协议中传输二进制数据
     */
    BASE64,

    /**
     * Hex（十六进制）编码
     * <p>
     * 使用 0-9 和 a-f 共 16 个字符进行编码
     * 编码后体积为原始数据的 2 倍
     * 适合调试和日志输出，可读性更好
     */
    HEX;
}
