# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [1.0.0] - 2026-05-15

### 🎉 Initial Release

#### ✨ Features
- **RSA 非对称加密**: 支持 1024/2048/4096 位密钥长度
- **SM2 国密非对称加密**: 中国国家密码管理局认证算法
- **AES 对称加密**: 支持 AES-128/192/256
- **SM4 国密对称加密**: 中国国密分组密码算法
- **Base64 编解码**: 通用编码方式
- **哈希算法**: MD5、SHA-256、SM3 国密哈希
- **策略模式设计**: 通过接口抽象不同算法，易于扩展
- **工厂模式创建**: 统一的工厂类管理加密器实例化
- **Spring Boot 自动配置**: 开箱即用，零配置启动
- **完整的类型定义**: Java 类型安全
- **详细的异常处理**: 自定义 EncryptException
- **完善的日志记录**: SLF4J 日志支持

#### 📦 API 设计
- `EncryptUtils` 工具类: 提供静态方法快速使用
- `IEncryptor` 接口: 面向对象的加密器抽象
- `EncryptorFactory` 工厂类: 根据算法类型创建实例
- `EncryptContext` 上下文: 统一配置参数传递
- `AlgorithmType` 枚举: 支持的算法类型定义
- `EncodeType` 枚举: 编码格式（Base64/Hex）

#### 📚 文档和示例
- 完整的 README.md 使用文档（500+ 行）
- 8 个详细的使用示例代码
- API 参考表（所有方法一览）
- 密钥生成指南（代码/OpenSSL/在线工具）
- 设计模式详解（策略/工厂/模板方法）
- 高级用法（混合加密/动态切换/批量处理）
- 安全建议和最佳实践
- 常见问题解答 FAQ

#### 🏗️ 项目结构
```
asymmetric-encrypt-scaffold/
├── pom.xml                          # Maven 配置
├── README.md                        # 主文档
├── LICENSE                          # MIT 许可证
├── CHANGELOG.md                     # 版本变更记录
├── CONTRIBUTING.md                  # 贡献指南
│
└── src/
    ├── main/java/
    │   └── com/scaffold/encrypt/
    │       ├── EncryptUtils.java           # 核心工具类
    │       ├── core/                       # 核心抽象层
    │       │   ├── IEncryptor.java         # 加密器接口
    │       │   ├── AbstractEncryptor.java  # 抽象基类
    │       │   ├── EncryptContext.java     # 加密上下文
    │       │   └── EncryptException.java   # 自定义异常
    │       ├── core/encryptor/             # 具体实现
    │       │   ├── RsaEncryptor.java      # RSA 加密器
    │       │   ├── Sm2Encryptor.java      # SM2 加密器
    │       │   ├── AesEncryptor.java      # AES 加密器
    │       │   ├── Sm4Encryptor.java      # SM4 加密器
    │       │   └── Base64Encryptor.java   # Base64 编码器
    │       ├── enumd/                      # 枚举定义
    │       │   ├── AlgorithmType.java     # 算法类型
    │       │   └── EncodeType.java        # 编码格式
    │       ├── factory/                    # 工厂类
    │       │   └── EncryptorFactory.java  # 加密器工厂
    │       ├── properties/                 # Spring 配置
    │       │   └── EncryptProperties.java # 配置属性
    │       ├── config/                     # 自动配置
    │       │   └── EncryptAutoConfiguration.java
    │       └── example/                    # 示例代码
    │           └── EncryptExample.java     # 8个完整示例
    │
    └── test/java/
        └── com/scaffold/encrypt/          # 单元测试
            ├── EncryptUtilsTest.java
            ├── RsaEncryptorTest.java
            ├── Sm2EncryptorTest.java
            ├── AesEncryptorTest.java
            ├── Sm4EncryptorTest.java
            └── EncryptorFactoryTest.java
```

#### 🔧 技术栈
- **Java**: 17+ (LTS)
- **Maven**: 3.8+
- **Hutool Crypto**: 5.8.25 (加密工具库)
- **Bouncy Castle**: 1.78 (国密算法支持)
- **Lombok**: 1.18.30 (简化代码)
- **SLF4J**: 2.0.11 (日志门面)
- **Spring Boot**: 3.x (可选依赖)

#### 🎯 适用场景
- 敏感数据加密存储（密码、银行卡号等）
- API 接口数据传输加密
- 配置文件敏感信息保护
- 用户隐私数据保护
- 符合国密标准要求的政府/金融项目

---

## [Unreleased]

### 🚀 Planned Features
- [ ] 支持 ECC 椭圆曲线加密
- [ ] 添加性能基准测试
- [ ] 支持流式加密（大文件）
- [ ] 添加 Kotlin 扩展库
- [ ] 集成 Spring Security OAuth2
- [ ] 提供微服务场景下的分布式密钥管理方案

### 🐛 Known Issues
- 无已知问题

---

## 版本说明

### 语义化版本控制 (Semantic Versioning)

本项目遵循 [SemVer 2.0.0](https://semver.org/) 规范：

- **MAJOR** (主版本号): 不兼容的 API 变更
- **MINOR** (次版本号): 向下兼容的功能新增
- **PATCH** (修订号): 向下兼容的问题修正

### 发布周期

- **正式版**: 每 3 个月发布一次（1月、4月、7月、10月）
- **补丁版本**: 随时发布（修复紧急问题）
- **预览版**: 新功能开发期间不定期发布

---

[1.0.0]: https://github.com/yourusername/asymmetric-encrypt-scaffold/releases/tag/v1.0.0
