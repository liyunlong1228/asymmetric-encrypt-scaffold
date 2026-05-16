package com.scaffold.encrypt.config;

import com.scaffold.encrypt.core.EncryptContext;
import com.scaffold.encrypt.core.IEncryptor;
import com.scaffold.encrypt.enumd.AlgorithmType;
import com.scaffold.encrypt.enumd.EncodeType;
import com.scaffold.encrypt.factory.EncryptorFactory;
import com.scaffold.encrypt.properties.EncryptProperties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 加密自动配置类
 * <p>
 * 当引入此脚手架的依赖并配置 scaffold.enable=true 时，自动创建加密器 Bean
 *
 * @author Scaffold Team
 * @version 1.0.0
 * @since 2026-05-15
 */
@Slf4j
@Configuration
@EnableConfigurationProperties(EncryptProperties.class)
@ConditionalOnProperty(prefix = "scaffold.encrypt", name = "enable", havingValue = "true", matchIfMissing = true)
public class EncryptAutoConfiguration {

    /**
     * 创建加密上下文 Bean
     *
     * @param properties 配置属性
     * @return EncryptContext 实例
     */
    @Bean
    @ConditionalOnMissingBean
    public EncryptContext encryptContext(EncryptProperties properties) {
        log.info("初始化加密上下文，算法类型: {}", properties.getAlgorithm());

        EncryptContext context = new EncryptContext();
        context.setAlgorithm(properties.getAlgorithm());
        context.setPassword(properties.getPassword());
        context.setPublicKey(properties.getPublicKey());
        context.setPrivateKey(properties.getPrivateKey());
        context.setEncode(properties.getEncode());

        return context;
    }

    /**
     * 创建默认加密器 Bean
     *
     * @param context 加密上下文
     * @return IEncryptor 实例
     */
    @Bean
    @ConditionalOnMissingBean
    public IEncryptor encryptor(EncryptContext context) {
        log.info("创建默认加密器，算法类型: {}", context.getAlgorithm());
        return EncryptorFactory.create(context.getAlgorithm(), context);
    }
}
