# 🔐 通用非对称加密脚手架 (Asymmetric Encrypt Scaffold)

[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)
[![Java Version](https://img.shields.io/badge/Java-17+-orange.svg)](https://www.oracle.com/java/technologies/downloads/)
[![Maven Central](https://img.shields.io/badge/Maven-JitPack-green.svg)](https://jitpack.io/#liyunlong1228/asymmetric-encrypt-scaffold)
[![Build Status](https://github.com/liyunlong1228/asymmetric-encrypt-scaffold/workflows/Build%20and%20Test/badge.svg)](https://github.com/liyunlong1228/asymmetric-encrypt-scaffold/actions)
[![Coverage](https://img.shields.io/badge/Coverage-80%25+-brightgreen.svg)](https://github.com/liyunlong1228/asymmetric-encrypt-scaffold)

基于 **RuoYi-Vue-Plus** 项目抽离的通用非对称加密解决方案，支持 **RSA、SM2、AES、SM4** 等多种加密算法，可直接集成到任何 Java/Spring Boot 项目中。

## 🚀 Maven 依赖（推荐）

### 通过 JitPack 使用（零配置，立即可用！）

#### ① 添加 JitPack 仓库到你的 `pom.xml`:

```xml
<repositories>
    <repository>
        <id>jitpack.io</id>
        <url>https://jitpack.io</url>
    </repository>
</repositories>
```

#### ② 添加依赖：

```xml
<dependency>
    <groupId>com.github.liyunlong1228</groupId>
    <artifactId>asymmetric-encrypt-scaffold</artifactId>
    <version>v1.0.0</version>
</dependency>
```

#### ③ 开始使用！

```java
import com.scaffold.encrypt.EncryptUtils;

public class QuickStart {
    public static void main(String[] args) {
        // 生成 RSA 密钥对
        Map<String, String> keys = EncryptUtils.generateRsaKey();
        
        // 公钥加密
        String encrypted = EncryptUtils.encryptByRsa("敏感数据", keys.get("publicKey"));
        
        // 私钥解密
        String decrypted = EncryptUtils.decryptByRsa(encrypted, keys.get("privateKey"));
        
        System.out.println(decrypted);  // 输出: 敏感数据
    }
}
```

**就这么简单！无需任何额外配置！** 🎉

---

### 方式二：本地安装（开发调试用）