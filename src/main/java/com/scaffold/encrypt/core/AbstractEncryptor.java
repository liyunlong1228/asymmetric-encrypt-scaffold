package com.scaffold.encrypt.core;

/**
 * 抽象加密器基类
 * <p>
 * 提供加密器的通用实现框架，所有具体的加密器都应该继承此类
 *
 * <h3>设计模式：</h3>
 * <ul>
 *     <li>模板方法模式：定义算法骨架，子类实现具体步骤</li>
 *     <li>策略模式：通过 {@link EncryptContext} 注入不同的配置</li>
 * </ul>
 *
 * @author Scaffold Team
 * @version 1.0.0
 * @since 2026-05-15
 */
public abstract class AbstractEncryptor implements IEncryptor {

    /**
     * 加密上下文，包含密钥、编码格式等配置信息
     */
    protected final EncryptContext context;

    /**
     * 构造函数
     *
     * @param context 加密上下文，包含必要的配置参数
     * @throws IllegalArgumentException 如果上下文为空或缺少必要参数
     */
    public AbstractEncryptor(EncryptContext context) {
        if (context == null) {
            throw new IllegalArgumentException("加密上下文不能为空");
        }
        this.context = context;
        validateContext();
    }

    /**
     * 校验上下文参数的合法性
     * <p>
     * 子类可以重写此方法以添加特定的校验逻辑
     *
     * @throws IllegalArgumentException 如果参数不合法
     */
    protected void validateContext() {
        // 默认不做任何校验，由子类根据需要重写
    }
}
