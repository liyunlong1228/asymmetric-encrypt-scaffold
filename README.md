# 🔐 通用非对称加密脚手架 (Asymmetric Encrypt Scaffold)

通用非对称加密解决方案，支持 **RSA、SM2、AES、SM4** 等多种加密算法，可直接集成到任何 Java/Spring Boot 项目中。

## ✨ 核心特性

### 🎯 加密算法支持

- **🔑 RSA 非对称加密**: 公钥加密，私钥解密，支持 1024/2048/4096 位密钥
- **🛡️ SM2 国密非对称加密**: 中国国家密码管理局认证算法，安全性高于 RSA
- **🔒 AES 对称加密**: 支持 AES-128/192/256，速度快，适合大量数据加密
- **🔐 SM4 国密对称加密**: 中国国密算法，密钥长度固定 128 位
- **📦 Base64 编解码**: 通用编码方式（严格来说不是加密）

### 📋 哈希算法支持

- **MD5**: 32位十六进制哈希值
- **SHA-256**: 64位十六进制哈希值
- **SM3 国密哈希**: 中国国密哈希算法

### 🚀 架构优势

- **策略模式设计**: 通过接口抽象不同算法，易于扩展新算法
- **工厂模式创建**: 统一的工厂类管理加密器实例化
- **Spring Boot 自动配置**: 开箱即用，零配置启动
- **完整的类型定义**: TypeScript/Java 双端类型安全
- **详细的异常处理**: 自定义异常类，清晰的错误信息
- **完善的日志记录**: 支持调试和生产环境日志级别控制

***

## 📦 快速开始

### 方式一：Maven 依赖引入（推荐）

#### 1. 安装到本地 Maven 仓库

```bash
# 进入脚手架目录
cd asymmetric-encrypt-scaffold

# 编译并安装到本地仓库
mvn clean install -DskipTests
```

#### 2. 在项目中引入依赖

```xml
<dependency>
    <groupId>com.scaffold</groupId>
    <artifactId>asymmetric-encrypt-scaffold</artifactId>
    <version>1.0.0</version>
</dependency>
```

### 方式二：直接复制源码

将 `src/main/java/com/scaffold` 目录复制到你的项目源码目录中。

***

## 🎯 使用示例

### 示例 1: RSA 非对称加密（最常用）

```java
import com.scaffold.encrypt.EncryptUtils;

public class RsaExample {
    public static void main(String[] args) {
        // 1. 生成 RSA 密钥对
        Map<String, String> keyPair = EncryptUtils.generateRsaKey();
        String publicKey = keyPair.get("publicKey");
        String privateKey = keyPair.get("privateKey");
        
        System.out.println("公钥: " + publicKey);
        System.out.println("私钥: " + privateKey);
        
        // 2. 使用公钥加密
        String originalData = "这是敏感数据";
        String encrypted = EncryptUtils.encryptByRsa(originalData, publicKey);
        System.out.println("加密后: " + encrypted);
        
        // 3. 使用私钥解密
        String decrypted = EncryptUtils.decryptByRsa(encrypted, privateKey);
        System.out.println("解密后: " + decrypted);
        
        // 验证
        assert originalData.equals(decrypted);
    }
}
```

### 示例 2: SM2 国密非对称加密（政府/金融项目）

```java
import com.scaffold.encrypt.EncryptUtils;

public class Sm2Example {
    public static void main(String[] args) {
        // 1. 生成 SM2 密钥对
        Map<String, String> keyPair = EncryptUtils.generateSm2Key();
        String publicKey = keyPair.get("publicKey");
        String privateKey = keyPair.get("privateKey");
        
        // 2. 公钥加密（Base64 输出）
        String encrypted = EncryptUtils.encryptBySm2("敏感信息", publicKey);
        
        // 3. 私钥解密
        String decrypted = EncryptUtils.decryptBySm2(encrypted, privateKey);
        
        System.out.println("解密结果: " + decrypted);
    }
}
```

### 示例 3: AES 对称加密（大数据量场景）

```java
import com.scaffold.encrypt.EncryptUtils;

public class AesExample {
    public static void main(String[] args) {
        String password = "1234567890123456";  // 16位密钥 (AES-128)
        // 或 "123456789012345678901234"      // 24位密钥 (AES-192)
        // 或 "12345678901234567890123456789012" // 32位密钥 (AES-256)
        
        String data = "需要加密的大量数据...";
        
        // 加密（Base64 输出）
        String encrypted = EncryptUtils.encryptByAes(data, password);
        
        // 解密
        String decrypted = EncryptUtils.decryptByAes(encrypted, password);
        
        System.out.println("解密成功: " + data.equals(decrypted));
    }
}
```

### 示例 4: 使用加密器接口（面向对象风格）

```java
import com.scaffold.encrypt.core.*;
import com.scaffold.encrypt.factory.EncryptorFactory;
import com.scaffold.encrypt.enumd.AlgorithmType;
import com.scaffold.encrypt.enumd.EncodeType;

public class EncryptorExample {
    public static void main(String[] args) {
        // 1. 创建上下文
        EncryptContext context = new EncryptContext();
        context.setPublicKey("你的RSA公钥");
        context.setPrivateKey("你的RSA私钥");
        
        // 2. 通过工厂创建加密器
        IEncryptor encryptor = EncryptorFactory.create(AlgorithmType.RSA, context);
        
        // 3. 加密
        String encrypted = encryptor.encrypt("敏感数据", EncodeType.BASE64);
        
        // 4. 解密
        String decrypted = encryptor.decrypt(encrypted);
        
        System.out.println("算法类型: " + encryptor.algorithm());
        System.out.println("解密成功: " + "敏感数据".equals(decrypted));
    }
}
```

### 示例 5: Spring Boot 自动配置

#### application.yml 配置

```yaml
scaffold:
  encrypt:
    enable: true                    # 启用加密功能
    algorithm: RSA                  # 默认算法: RSA/SM2/AES/SM4/BASE64
    public-key: ${RSA_PUBLIC_KEY}   # 从环境变量读取公钥
    private-key: ${RSA_PRIVATE_KEY} # 从环境变量读取私钥
    encode: BASE64                  # 编码格式: BASE64/HEX
```

#### Java 代码中使用

```java
@RestController
@RequestMapping("/api/demo")
public class DemoController {

    @Autowired
    private IEncryptor encryptor;  // 自动注入
    
    @PostMapping("/encrypt")
    public ResponseEntity<String> encrypt(@RequestBody String data) {
        String encrypted = encryptor.encrypt(data, EncodeType.BASE64);
        return ResponseEntity.ok(encrypted);
    }
    
    @PostMapping("/decrypt")
    public ResponseEntity<String> decrypt(@RequestBody String encryptedData) {
        String decrypted = encryptor.decrypt(encryptedData);
        return ResponseEntity.ok(decrypted);
    }
}
```

***

## 🏗️ 项目结构

```
asymmetric-encrypt-scaffold/
├── pom.xml                                    # Maven 配置文件
├── README.md                                  # 说明文档（本文件）
├── .gitignore                                 # Git 忽略配置
│
├── src/main/java/com/scaffold/encrypt/
│   ├── EncryptUtils.java                      # 🔧 核心工具类（静态方法）
│   │
│   ├── core/                                  # 📦 核心抽象层
│   │   ├── IEncryptor.java                    # 加密器接口
│   │   ├── AbstractEncryptor.java             # 抽象加密器基类
│   │   ├── EncryptContext.java                # 加密上下文（配置参数）
│   │   └── EncryptException.java              # 自定义异常类
│   │
│   ├── core/encryptor/                        # 🔐 具体加密器实现
│   │   ├── RsaEncryptor.java                 # RSA 非对称加密器
│   │   ├── Sm2Encryptor.java                 # SM2 国密非对称加密器
│   │   ├── AesEncryptor.java                 # AES 对称加密器
│   │   ├── Sm4Encryptor.java                 # SM4 国密对称加密器
│   │   └── Base64Encryptor.java              # Base64 编解码器
│   │
│   ├── enumd/                                 # 📊 枚举定义
│   │   ├── AlgorithmType.java                # 算法类型枚举
│   │   └── EncodeType.java                   # 编码格式枚举
│   │
│   ├── factory/                               # 🏭 工厂类
│   │   └── EncryptorFactory.java             # 加密器工厂
│   │
│   ├── properties/                            # ⚙️ 配置属性
│   │   └── EncryptProperties.java            # Spring Boot 配置属性
│   │
│   └── config/                                # 🚀 自动配置
│       └── EncryptAutoConfiguration.java     # Spring Boot 自动配置
│
└── src/main/resources/
    └── META-INF/spring/
        └── org.springframework.boot.autoconfigure.AutoConfiguration.imports  # 自动配置注册
```

***

## ⚙️ API 参考

### EncryptUtils 工具类方法

| 方法名                                | 说明                | 参数                    | 返回值                   |
| ---------------------------------- | ----------------- | --------------------- | --------------------- |
| **非对称加密**                          | <br />            | <br />                | <br />                |
| `generateRsaKey()`                 | 生成 RSA 密钥对        | 无                     | `Map<String, String>` |
| `generateRsaKey(int)`              | 生成指定位数的 RSA 密钥对   | 密钥位数 (1024/2048/4096) | `Map<String, String>` |
| `encryptByRsa(data, publicKey)`    | RSA 公钥加密 (Base64) | 数据, 公钥                | 加密字符串                 |
| `encryptByRsaHex(data, publicKey)` | RSA 公钥加密 (Hex)    | 数据, 公钥                | 加密字符串                 |
| `decryptByRsa(data, privateKey)`   | RSA 私钥解密          | 密文, 私钥                | 原始字符串                 |
| `generateSm2Key()`                 | 生成 SM2 密钥对        | 无                     | `Map<String, String>` |
| `encryptBySm2(data, publicKey)`    | SM2 公钥加密 (Base64) | 数据, 公钥                | 加密字符串                 |
| `encryptBySm2Hex(data, publicKey)` | SM2 公钥加密 (Hex)    | 数据, 公钥                | 加密字符串                 |
| `decryptBySm2(data, privateKey)`   | SM2 私钥解密          | 密文, 私钥                | 原始字符串                 |
| **对称加密**                           | <br />            | <br />                | <br />                |
| `encryptByAes(data, password)`     | AES 加密 (Base64)   | 数据, 密钥(16/24/32位)     | 加密字符串                 |
| `encryptByAesHex(data, password)`  | AES 加密 (Hex)      | 数据, 密钥(16/24/32位)     | 加密字符串                 |
| `decryptByAes(data, password)`     | AES 解密            | 密文, 密钥(16/24/32位)     | 原始字符串                 |
| `encryptBySm4(data, password)`     | SM4 加密 (Base64)   | 数据, 密钥(16位)           | 加密字符串                 |
| `encryptBySm4Hex(data, password)`  | SM4 加密 (Hex)      | 数据, 密钥(16位)           | 加密字符串                 |
| `decryptBySm4(data, password)`     | SM4 解密            | 密文, 密钥(16位)           | 原始字符串                 |
| **编解码**                            | <br />            | <br />                | <br />                |
| `encryptByBase64(data)`            | Base64 编码         | 数据                    | 编码字符串                 |
| `decryptByBase64(data)`            | Base64 解码         | 编码字符串                 | 原始字符串                 |
| **哈希**                             | <br />            | <br />                | <br />                |
| `encryptByMd5(data)`               | MD5 哈希            | 数据                    | 32位哈希值                |
| `encryptBySha256(data)`            | SHA-256 哈希        | 数据                    | 64位哈希值                |
| `encryptBySm3(data)`               | SM3 哈希            | 数据                    | 64位哈希值                |
| **工具方法**                           | <br />            | <br />                | <br />                |
| `generateAesKey(int)`              | 生成随机 AES 密钥       | 密钥长度(16/24/32)        | 密钥字符串                 |
| `generateSm4Key()`                 | 生成随机 SM4 密钥       | 无                     | 16位密钥字符串              |

***

## 🔑 密钥生成指南

### RSA 密钥对生成

#### 方法1: 使用代码生成（推荐）

```java
Map<String, String> rsaKeys = EncryptUtils.generateRsaKey(2048);  // 推荐 2048 位
String publicKey = rsaKeys.get("publicKey");
String privateKey = rsaKeys.get("privateKey");

System.out.println("=== RSA 公钥 ===");
System.out.println(publicKey);
System.out.println("\n=== RSA 私钥 ===");
System.out.println(privateKey);
```

#### 方法2: 使用 OpenSSL 命令行

```bash
# 生成 2048 位 RSA 私钥
openssl genrsa -out private_key.pem 2048

# 从私钥导出公钥
openssl rsa -in private_key.pem -pubout -out public_key.pem

# 查看公钥（Base64 格式）
cat public_key.pem

# 转换为单行格式（适合配置文件）
openssl rsa -in private_key.pem -pubout -outform PEM 2>/dev/null | grep -v "^-\|^$" | tr -d '\n'
```

#### 方法3: 在线工具生成

访问 <http://web.chacuo.net/netrsakeypair> 生成

### SM2 密钥对生成

```java
Map<String, String> sm2Keys = EncryptUtils.generateSm2Key();
String publicKey = sm2Keys.get("publicKey");
String privateKey = sm2Keys.get("privateKey");
```

### 密钥长度建议

| 算法      | 推荐密钥长度    | 安全等级  | 性能影响 |
| ------- | --------- | ----- | ---- |
| **RSA** | 2048 位    | ⭐⭐⭐⭐  | 中等   |
| **RSA** | 4096 位    | ⭐⭐⭐⭐⭐ | 较慢   |
| **SM2** | 256 位（固定） | ⭐⭐⭐⭐⭐ | 中等   |
| **AES** | 256 位     | ⭐⭐⭐⭐⭐ | 最快   |
| **SM4** | 128 位（固定） | ⭐⭐⭐⭐  | 很快   |

***

## 🎨 设计模式说明

### 1️⃣ 策略模式 (Strategy Pattern)

**目的**: 定义一系列算法，将每个算法封装起来，并使它们可以相互替换

```
IEncryptor (接口)
    ↓
AbstractEncryptor (抽象基类)
    ↓
├─────────────┬─────────────┬─────────────┬─────────────┐
RsaEncryptor  Sm2Encryptor  AesEncryptor  Sm4Encryptor  Base64Encryptor
(RSA算法)     (SM2算法)     (AES算法)     (SM4算法)     (Base64编码)
```

**优势**:

- ✅ 新增算法只需新增实现类，无需修改现有代码
- ✅ 运行时动态切换算法
- ✅ 符合开闭原则（OCP）

### 2️⃣ 工厂模式 (Factory Pattern)

**目的**: 创建对象的逻辑封装在工厂类中，客户端无需知道具体实现类

```java
// 客户端代码
IEncryptor encryptor = EncryptorFactory.create(AlgorithmType.RSA, context);

// 工厂内部根据算法类型选择具体实现
public static IEncryptor create(AlgorithmType type, EncryptContext ctx) {
    return switch (type) {
        case RSA -> new RsaEncryptor(ctx);
        case SM2 -> new Sm2Encryptor(ctx);
        // ...
    };
}
```

**优势**:

- ✅ 解耦客户端与具体实现类
- ✅ 集中管理对象创建逻辑
- ✅ 易于扩展和维护

### 3️⃣ 模板方法模式 (Template Method Pattern)

**目的**: 在基类中定义算法骨架，子类实现具体步骤

```java
public abstract class AbstractEncryptor implements IEncryptor {
    
    protected final EncryptContext context;
    
    public AbstractEncryptor(EncryptContext context) {
        this.context = context;
        validateContext();  // 模板方法：校验上下文
    }
    
    protected void validateContext() {
        // 默认实现：不做校验
        // 子类可重写此方法添加特定校验逻辑
    }
}
```

**优势**:

- ✅ 复用公共逻辑
- ✅ 强制子类遵循统一的结构
- ✅ 提供扩展点（钩子方法）

***

## 🔧 高级用法

### 动态切换加密算法

```java
// 场景：根据用户角色或配置动态选择算法
public class DynamicEncryptionService {
    
    public String encrypt(String data, AlgorithmType algorithm, EncryptContext context) {
        IEncryptor encryptor = EncryptorFactory.create(algorithm, context);
        return encryptor.encrypt(data, EncodeType.BASE64);
    }
}

// 使用
EncryptContext context = new EncryptContext();
context.setPublicKey(publicKey);
context.setPrivateKey(privateKey);

String encrypted = dynamicService.encrypt(data, AlgorithmType.RSA, context);
```

### 混合加密方案（RSA + AES）

**适用场景**: 需要同时兼顾安全性和性能

```java
public class HybridEncryption {
    
    /**
     * 加密流程：
     * 1. 生成随机 AES 密钥
     * 2. 用 AES 密钥加密原始数据
     * 3. 用 RSA 公钥加密 AES 密钥
     * 4. 返回 [加密后的AES密钥] + [加密后的数据]
     */
    public EncryptedResult hybridEncrypt(String data, String rsaPublicKey) {
        // 1. 生成随机 AES 密钥
        String aesKey = EncryptUtils.generateAesKey(16);  // AES-128
        
        // 2. 用 AES 加密数据
        String encryptedData = EncryptUtils.encryptByAes(data, aesKey);
        
        // 3. 用 RSA 公钥加密 AES 密钥
        String encryptedAesKey = EncryptUtils.encryptByRsa(aesKey, rsaPublicKey);
        
        return new EncryptedResult(encryptedAesKey, encryptedData);
    }
    
    /**
     * 解密流程：
     * 1. 用 RSA 私钥解密得到 AES 密钥
     * 2. 用 AES 密钥解密得到原始数据
     */
    public String hybridDecrypt(EncryptedResult result, String rsaPrivateKey) {
        // 1. 用 RSA 私钥解密 AES 密钥
        String aesKey = EncryptUtils.decryptByRsa(result.getEncryptedAesKey(), rsaPrivateKey);
        
        // 2. 用 AES 密钥解密数据
        return EncryptUtils.decryptByAes(result.getEncryptedData(), aesKey);
    }
}

@Data
@AllArgsConstructor
class EncryptedResult {
    private String encryptedAesKey;
    private String encryptedData;
}
```

**为什么使用混合加密？**

- ✅ RSA 安全但慢 → 只用于加密短密钥
- ✅ AES 快速 → 用于加密大量数据
- ✅ 结合两者优点 → 既安全又高效

### 批量加解密

```java
public class BatchEncryption {
    
    public List<String> batchEncrypt(List<String> dataList, IEncryptor encryptor) {
        return dataList.stream()
                .map(data -> encryptor.encrypt(data, EncodeType.BASE64))
                .collect(Collectors.toList());
    }
    
    public List<String> batchDecrypt(List<String> encryptedList, IEncryptor encryptor) {
        return encryptedList.stream()
                .map(encryptor::decrypt)
                .collect(Collectors.toList());
    }
}
```

***

## ⚠️ 注意事项

### 安全建议

1. **密钥管理**
   - ❌ 不要将硬编码的密钥提交到代码仓库
   - ✅ 使用环境变量或配置中心管理密钥
   - ✅ 定期轮换密钥（建议每 90 天）
   - ✅ 生产环境和测试环境使用不同的密钥
2. **算法选择**
   - **一般项目**: 使用 RSA-2048 或 AES-256
   - **政府/金融项目**: 必须使用 SM2/SM3/SM4 国密算法
   - **高性能场景**: 优先使用 AES 或 SM4 对称加密
3. **前端加密限制**
   - ⚠️ 前端 JavaScript 不建议存放私钥（代码透明）
   - ✅ 前端只做加密（公钥），解密在后端完成
   - ✅ 如需前后端都解密，考虑使用对称加密（共享密钥）
4. **性能考量**
   - RSA/SM2 加密速度较慢，避免加密大段文本
   - 单次 RSA 加密的数据大小有限制（取决于密钥长度）
   - 大数据量建议使用混合加密方案

### 常见问题

**Q: RSA 加密报错 "Data must not be longer than xxx bytes"？**

A: RSA 单次加密的数据长度受限于密钥长度。例如：

- RSA-1024: 最大 117 字节
- RSA-2048: 最大 245 字节
- RSA-4096: 最大 501 字节

**解决方案**: 使用混合加密（先 AES 加密数据，再 RSA 加密 AES 密钥）

**Q: 如何判断应该使用哪种编码格式？**

A:

- **Base64**: 体积小（原数据的 4/3 倍），适合网络传输和存储
- **Hex**: 可读性好（纯数字+字母），适合日志输出和调试

**Q: 国密算法（SM2/SM3/SM4）必须使用吗？**

A: 取决于项目要求：

- 一般商业项目: 可选，推荐使用以符合国家趋势
- 政府/金融/涉密项目: 强制要求
- 国际项目: 使用 RSA/AES 即可

***

## 🔄 与原项目的对比

### 原项目位置

```
ruoyi-common/ruoyi-common-encrypt/src/main/java/org/dromara/common/encrypt/
├── utils/EncryptUtils.java           ← 原始实现
├── core/encryptor/RsaEncryptor.java  ← 原始实现
├── core/encryptor/Sm2Encryptor.java  ← 原始实现
└── ...其他文件
```

### 脚手架改进点

| 特性            | 原项目                    | 本脚手架                               |
| ------------- | ---------------------- | ---------------------------------- |
| **独立性**       | 依赖 ruoyi-common-core   | ✅ 零依赖（仅依赖 hutool 和 bouncycastle）   |
| **可复用性**      | 只能在 RuoYi 项目中使用        | ✅ 可在任何 Java 项目中使用                  |
| **文档完整性**     | 仅 Javadoc 注释           | ✅ 完整的使用文档和示例                       |
| **Spring 集成** | 深度耦合 RuoYi 框架          | ✅ 标准 Spring Boot AutoConfiguration |
| **错误处理**      | 直接抛出 RuntimeException  | ✅ 自定义 EncryptException             |
| **日志记录**      | 无                      | ✅ SLF4J 日志，支持 DEBUG/INFO/ERROR     |
| **工厂模式**      | 无                      | ✅ EncryptorFactory 统一管理            |
| **配置灵活性**     | 固定前缀 mybatis-encryptor | ✅ 可自定义 scaffold.encrypt.\*         |

***

## 📚 扩展阅读

### 推荐学习资源

- [Hutool Crypto 文档](https://hutool.cn/docs/#/crypto/简介)
- [Bouncy Castle 官网](https://www.bouncycastle.org/)
- [国密算法标准](https://openstd.samr.gov.cn/)
- [RSA 算法原理](https://zh.wikipedia.org/wiki/RSA%E5%8A%A0%E5%AF%86%E7%AE%97%E6%B3%95)

### 相关 RFC 标准

- [RFC 2313 - PKCS #1: RSA Encryption](https://tools.ietf.org/html/rfc2313)
- [RFC 5652 - Cryptographic Message Syntax](https://tools.ietf.org/html/rfc5652)
- [GM/T 0003-2012 - SM2 椭圆曲线公钥密码算法](国家标准)

***

## 🤝 贡献指南

欢迎贡献代码！请遵循以下步骤：

1. Fork 本仓库
2. 创建特性分支 (`git checkout -b feature/amazing-feature`)
3. 提交更改 (`git commit -m 'Add amazing feature'`)
4. 推送到分支 (`git push origin feature/amazing-feature`)
5. 提交 Pull Request

### 代码规范

- 遵循阿里巴巴 Java 开发手册
- 所有公共方法必须有 Javadoc 注释
- 单元测试覆盖率 > 80%
- 使用 Checkstyle 和 SpotBugs 进行代码质量检查

***

## 📄 License

MIT License

Copyright (c) 2026 Scaffold Team

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT.

***

## 📞 技术支持

- **问题反馈**: 请提交 GitHub Issue

<br />

<br />

<br />

、

<br />

<br />

<br />

<br />

<br />

- **功能建议**: 欢迎 Pull Request 或讨论
- **商业合作**: 请联系维护者

***

## 🎉 更新日志

### v1.0.0 (2026-05-15)

- ✨ 初始版本发布
- ✅ 支持 RSA、SM2、AES、SM4、Base64 五种算法
- ✅ 完整的工具类和面向对象两种使用方式
- ✅ Spring Boot 自动配置支持
- ✅ 详尽的文档和示例代码
- ✅ 工厂模式和策略模式设计

***

**Made with ❤️ by Scaffold Team**
