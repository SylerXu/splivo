# Splivo

[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)
[![Java](https://img.shields.io/badge/Java-17-blue.svg)](https://openjdk.org/projects/jdk/17/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.12-brightgreen.svg)](https://spring.io/projects/spring-boot)

基于领域驱动设计（DDD）的分账结算引擎，采用多模块 Maven 项目结构。

> A DDD-based payment settlement engine built with Spring Boot 3 and multi-module Maven.

## 技术栈

| 技术                    | 版本            |
|-----------------------|---------------|
| JDK                   | 17            |
| Spring Boot           | 3.2.12        |
| MyBatis-Plus          | 3.5.12        |
| RocketMQ (Aliyun ONS) | 1.8.8.8.Final |
| Redis (Redisson)      | 3.52.0        |
| Forest HTTP Client    | 1.7.1         |

## 架构设计

项目采用经典 DDD 四层架构：

```
settlement-bootstrap   启动层（配置、装配）
       ↓
settlement-adapter     适配器层（Controller、MQ Listener）
       ↓
settlement-app         应用层（应用服务、命令/查询编排）
       ↓
settlement-domain      领域层（实体、领域服务、仓储接口）
       ↑
settlement-infra       基础设施层（MyBatis、Redis、HTTP Client）

settlement-common      公共层（工具类、常量、异常）
```

依赖方向：`Adapter → App → Domain ← Infra`，Domain 层不依赖任何业务层。

## 快速开始

### 前置条件

- JDK 17+
- Maven 3.8+
- MySQL 8.0+
- Redis 6.0+

### 1. 克隆仓库

```bash
git clone https://github.com/SylerXu/splivo.git
cd splivo
```

### 2. 配置

```bash
cp settlement-bootstrap/src/main/resources/application-dev.yml.example \
   settlement-bootstrap/src/main/resources/application-dev.yml
```

编辑 `application-dev.yml`，填入数据库、Redis 等连接信息（所有敏感项均支持环境变量覆盖）。

### 3. 构建并运行

```bash
mvn clean install -DskipTests
cd settlement-bootstrap
mvn spring-boot:run
```

### 4. 访问 API 文档

```
http://localhost:8080/doc.html
```

## 环境变量参考

| 变量                 | 说明               | 默认值                                      |
|--------------------|------------------|------------------------------------------|
| `DB_URL`           | MySQL JDBC URL   | `jdbc:mysql://localhost:3306/settlement` |
| `DB_USERNAME`      | 数据库用户名           | `root`                                   |
| `DB_PASSWORD`      | 数据库密码            | 空                                        |
| `REDIS_HOST`       | Redis 主机         | `localhost`                              |
| `REDIS_PASSWORD`   | Redis 密码         | 空                                        |
| `MQ_ACCESS_KEY`    | 阿里云 MQ AccessKey | 空                                        |
| `MQ_SECRET_KEY`    | 阿里云 MQ SecretKey | 空                                        |
| `MQ_NAME_SRV_ADDR` | MQ NameServer 地址 | `http://localhost:9876`                  |

## 核心业务领域

- **分账规则管理**：配置和管理分账规则（支持多维度匹配）
- **分账计算**：根据规则计算各方分账金额
- **支付结算**：处理支付回调、结算流程编排

## Contributing

欢迎提交 Issue 和 Pull Request。

## License

[MIT](LICENSE) © 2026 Syler Xu
