# warehouse

## Spring Boot 3 示例工程

在 `server/` 目录下提供了一个使用 Spring Boot 3（Java 17） 的后端示例，包含：

- `spring-boot-starter-web` 与 `spring-boot-starter-thymeleaf`，提供基础 MVC 能力与示例视图。
- 简单的业务服务 `GreetingService`，通过 `HomeController` 暴露到页面与 `/api/greeting`。
- Actuator 健康检查与信息端点已开启（`/actuator/health`、`/actuator/info`）。
- `application.yml` 配置了端口与基础元数据。

### 运行

在本地确保已安装 JDK 17+ 与 Maven。

```bash
cd server
./mvnw spring-boot:run
```

若环境中未安装 Maven，可将 `mvnw` 中的 `mvn` 替换为本地 Maven 路径，或直接执行：

```bash
mvn -f server/pom.xml spring-boot:run
```

应用启动后访问：

- 首页：`http://localhost:8080/`
- Actuator：`http://localhost:8080/actuator/health`

### 构建

```bash
cd server
./mvnw clean package
```

构建产物位于 `server/target/` 下的可执行 Jar。
