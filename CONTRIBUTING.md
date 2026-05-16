# 贡献指南 (Contributing Guide)

感谢您考虑为 **Asymmetric Encrypt Scaffold** 做贡献！🎉

本文档将指导您如何参与项目开发、提交代码和报告问题。

---

## 📋 目录

- [行为准则](#-行为准则)
- [如何贡献](#-如何贡献)
  - [报告 Bug](#报告-bug)
  - [功能建议](#功能建议)
  - [代码贡献](#代码贡献)
- [开发流程](#-开发流程)
  - [环境准备](#环境准备)
  - [构建项目](#构建项目)
  - [运行测试](#运行测试)
  - [代码规范](#代码规范)
- [Pull Request 流程](#pull-request-流程)
- [发布流程](#-发布流程)

---

## 🤝 行为准则

本项目采用 **友好、包容、尊重** 的社区文化：

- ✅ 尊重他人，保持专业
- ✅ 接受建设性批评
- ✅ 关注对社区最有利的事情
- ✅ 对其他社区成员表示同理心

---

## 🚀 如何贡献

### 报告 Bug

在提交 Issue 前，请确认：

1. ✅ 搜索现有的 Issues，避免重复提交
2. ✅ 使用最新的版本（检查是否已修复）
3. ✅ 提供可复现的最小化示例

**Issue 模板**：

```markdown
## Bug 描述
简要描述遇到的问题

## 复现步骤
1. 执行 '...'
2. 然后执行 '...'
3. 观察到错误 '...'

## 期望行为
描述应该发生什么

## 实际行为
描述实际发生了什么

## 环境信息
- OS: [e.g. Windows 11, macOS 14, Ubuntu 22.04]
- Java: [e.g. JDK 17, JDK 21]
- Maven: [e.g. 3.9.x]
- 本项目版本: [e.g. 1.0.0]

## 额外信息
- 错误日志/堆栈跟踪
- 相关代码片段
```

### 功能建议

我们欢迎新功能建议！请提供：

1. 📝 清晰的功能描述和使用场景
2. 💡 您设想的 API 设计（如果适用）
3. 🔗 是否有类似项目的参考实现
4. ⚠️ 可能的破坏性变更说明

### 代码贡献

#### 小改动（文档修复、错别字等）

直接 Fork → 修改 → 提交 PR 即可。

#### 大改动（新功能、重构等）

1. 先提 **Issue** 讨论方案（获得维护者认可后再开发）
2. 创建分支进行开发
3. 编写完整的单元测试
4. 更新相关文档
5. 提交 PR 并等待 Code Review

---

## 💻 开发流程

### 环境准备

#### 必需软件

| 软件 | 版本要求 | 安装方式 |
|------|---------|---------|
| **JDK** | 17+ (推荐 LTS) | [Adoptium](https://adoptium.net/) 或 [Oracle JDK](https://www.oracle.com/java/technologies/downloads/) |
| **Maven** | 3.8+ | [Maven 官网](https://maven.apache.org/download.cgi) |
| **Git** | 最新版 | [Git 官网](https://git-scm.com/downloads) |
| **IDE** | IntelliJ IDEA / VS Code | 推荐 |

#### 克隆仓库

```bash
# Fork 仓库到你的 GitHub 账号后
git clone https://github.com/liyunlong1228/asymmetric-encrypt-scaffold.git
cd asymmetric-encrypt-scaffold
```

### 构建项目

```bash
# 编译项目（跳过测试）
mvn clean compile -DskipTests

# 完整构建（包括运行测试）
mvn clean install

# 打包（生成 JAR 文件）
mvn clean package -DskipTests

# 生成文档站点
mvn javadoc:javadoc
```

### 运行测试

```bash
# 运行所有测试
mvn test

# 运行特定测试类
mvn test -Dtest=EncryptUtilsTest

# 运行特定测试方法
mvn test -Dtest=EncryptUtilsTest#testRsaEncryptDecrypt

# 生成测试覆盖率报告
mvn jacoco:report
# 报告位置: target/site/jacoco/index.html
```

### 代码规范

#### Java 代码规范

遵循 **阿里巴巴 Java 开发手册**：

✅ **命名规范**
```java
// 类名：大驼峰
public class RsaEncryptor { }

// 方法名：小驼峰
public String encrypt(String data) { }

// 常量：全大写下划线分隔
public static final String PUBLIC_KEY = "publicKey";

// 包名：全小写
package com.scaffold.encrypt.core;
```

✅ **注释规范**
```java
/**
 * RSA 非对称加密器实现
 * 
 * <p>使用 RSA 算法进行非对称加密，公钥用于加密，私钥用于解密</p>
 *
 * <h3>使用示例：</h3>
 * <pre>{@code
 * RsaEncryptor encryptor = new RsaEncryptor(context);
 * String encrypted = encryptor.encrypt("data", EncodeType.BASE64);
 * }</pre>
 *
 * @author Your Name
 * @version 1.0.0
 * @since 2026-05-15
 */
public class RsaEncryptor {
    /**
     * 使用 RSA 公钥加密数据
     *
     * @param value      待加密的原始字符串
     * @param encodeType 编码格式（Base64 或 Hex）
     * @return 加密后的字符串
     * @throws EncryptException 如果加密失败
     */
    public String encrypt(String value, EncodeType encodeType) {
        // 实现...
    }
}
```

✅ **异常处理**
```java
// ✅ 正确：使用自定义异常
throw new EncryptException("RSA 公钥不能为空");

// ❌ 错误：使用原始 RuntimeException
throw new RuntimeException("RSA 公钥不能为空");
```

✅ **日志规范**
```java
// ✅ DEBUG：详细的调试信息
log.debug("开始 RSA 加密，数据长度: {}", data.length());

// ✅ INFO：重要的业务节点
log.info("初始化 RSA 加密器成功");

// ✅ WARN：可恢复的异常情况
log.warn("密钥长度不符合要求，使用默认值");

// ❌ ERROR：不可恢复的错误（仅在 catch 块中使用）
log.error("RSA 加密失败", exception);
```

#### Git Commit 规范

使用 **Conventional Commits** 格式：

```
<type>(<scope>): <subject>

<body>

<footer>
```

**Type 类型**:
- `feat`: 新功能
- `fix`: 修复 Bug
- `docs`: 文档更新
- `style`: 代码格式调整（不影响逻辑）
- `refactor`: 重构（不是新功能也不是修复）
- `perf`: 性能优化
- `test`: 测试相关
- `chore**: 构建/工具链/辅助工具变动

**示例**:

```bash
# 新功能
git commit -m "feat(rsa): 支持 4096 位 RSA 密钥"

# 修复 Bug
git commit -m "fix(sm2): 修复 SM2 解密时中文乱码问题"

# 文档更新
git commit -m "docs(readme): 添加混合加密示例代码"

# 重构
git commit -m "refactor(core): 优化 EncryptContext 参数校验逻辑"
```

---

## 🔄 Pull Request 流程

### 1. 创建分支

```bash
# 从 main 分支创建特性分支
git checkout -b feature/your-feature-name

# 或修复分支
git checkout -b fix/issue-number-description
```

**分支命名规范**:
- 功能: `feature/xxx`
- 修复: `fix/#123-bug-description`
- 文档: `docs/update-readme`
- 重构: `refactor/optimize-xxx`

### 2. 开发并提交

```bash
# 编写代码...

# 添加到暂存区
git add .

# 提交（遵循 Commit 规范）
git commit -m "feat(xxx): 添加新功能描述"

# 推送到你的 Fork 仓库
git push origin feature/your-feature-name
```

### 3. 创建 Pull Request

1. 访问 GitHub 仓库页面
2. 点击 "New Pull Request" 按钮
3. 选择你的分支作为源分支
4. 填写 PR 模板：

```markdown
## 变更类型
- [ ] Bug 修复
- [ ] 新功能
- [ ] 重构
- [ ] 文档更新
- [ ] 其他: _______

## 变更描述
简要描述本次变更的内容和原因

## 测试清单
- [ ] 已通过所有现有测试 (`mvn test`)
- [ ] 已添加新的单元测试
- [ ] 已手动验证功能正常
- [ ] 已更新相关文档（README/CHANGELOG）

## 截图/演示（可选）
如果有 UI 变更或复杂功能，请附上截图或 GIF

## 关联 Issue
Fixes #123 （如果有对应的 Issue）
```

### 4. Code Review

- 维护者会在 48 小时内进行 Review
- 根据反馈修改代码
- 通过 Review 后合并到主分支

---

## 📦 发布流程

### 版本号规则

遵循 [Semantic Versioning](https://semver.org/):

- **MAJOR.MINOR.PATCH**
  - MAJOR: 不兼容的 API 变更
  - MINOR: 向下兼容的新功能
  - PATCH: 向下兼容的问题修复

### 发布步骤

1. **更新版本号**
   ```bash
   # 编辑 pom.xml
   <version>1.0.1</version>
   ```

2. **更新 CHANGELOG.md**
   ```markdown
   ## [1.0.1] - 2026-05-20
   
   ### Fixed
   - 修复 SM2 解密中文乱码问题 (#123)
   
   ### Changed
   - 优化 AES 密钥校验性能 (#124)
   ```

3. **创建 Git Tag**
   ```bash
   git tag v1.0.1
   git push origin v1.0.1
   ```

4. **发布到 Maven Central**
   ```bash
   mvn clean deploy -P release
   ```

5. **创建 GitHub Release**
   - 访问 Releases 页面
   - 点击 "Draft a new release"
   - 选择 Tag: `v1.0.1`
   - 填写 Release Notes（从 CHANGELOG 复制）
   - 发布

---

## 🏆 贡献者列表

感谢以下贡献者的付出！

<!-- 贡献者将通过 GitHub 自动添加 -->

<a href="https://github.com/yourusername/asymmetric-encrypt-scaffold/graphs/contributors">
  <img src="https://contrib.rocks/image?repo=yourusername/asymmetric-encrypt-scaffold" />
</a>

---

## 💬 联系方式

- **GitHub Issues**: [提交 Issue](https://github.com/yourusername/asymmetric-encrypt-scaffold/issues)
- **Discussions**: [参与讨论](https://github.com/yourusername/asymmetric-encrypt-scaffold/discussions)
- **Email**: your-email@example.com

---

## 📄 许可证

通过向本项目贡献代码，您同意您的贡献将在 **MIT License** 下授权。

---

再次感谢您的贡献！🎉
