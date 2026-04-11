# MyBlogs 博客系统

一个基于 Spring Boot 3 + MyBatis-Plus + Spring Security + JWT 的现代化博客系统。

## 技术栈

- **后端框架**: Spring Boot 3.2.0
- **ORM 框架**: MyBatis-Plus 3.5.5
- **数据库**: MySQL
- **安全框架**: Spring Security + JWT
- **Java 版本**: JDK 17
- **构建工具**: Maven

## 功能特性

### 1. 用户系统
- 用户注册
- 用户登录
- JWT 令牌认证
- 密码加密存储

### 2. 文章管理
- 发布文章
- 查看文章列表（分页）
- 查看文章详情
- 更新文章（仅作者可操作）
- 删除文章（仅作者可操作）

### 3. 安全特性
- JWT 令牌验证
- 权限控制（仅作者可修改/删除自己的文章）
- 密码 BCrypt 加密

## 项目结构

```
MyBlogs/
├── src/
│   ├── main/
│   │   ├── java/com/example/myblogs/
│   │   │   ├── controller/       # 控制器
│   │   │   ├── config/           # 配置类
│   │   │   ├── dto/              # 数据传输对象
│   │   │   ├── entity/           # 实体类
│   │   │   ├── exception/        # 异常处理
│   │   │   ├── mapper/           # MyBatis 映射器
│   │   │   ├── response/         # 响应封装
│   │   │   ├── service/          # 业务逻辑
│   │   │   └── MyBlogsApplication.java  # 应用主类
│   │   └── resources/
│   │       ├── application.properties  # 配置文件
│   │       └── mapper/           # MyBatis XML 映射文件
│   └── test/                     # 测试代码
├── pom.xml                       # Maven 配置文件
└── README.md                     # 项目说明
```

## 环境要求

- JDK 17 或更高版本
- Maven 3.6 或更高版本
- MySQL 5.7 或更高版本

## 快速开始

### 1. 配置数据库

在 `application.properties` 文件中配置数据库连接信息：

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/myblogs?useUnicode=true&characterEncoding=utf-8&serverTimezone=Asia/Shanghai
spring.datasource.username=root
spring.datasource.password=your_password
```

### 2. 构建项目

```bash
mvn clean compile
```

### 3. 运行项目

```bash
mvn spring-boot:run
```

项目将在 `http://localhost:8080` 启动。

## API 接口

### 认证接口

| 方法 | 路径 | 功能 |
|------|------|------|
| POST | `/api/auth/register` | 用户注册 |
| POST | `/api/auth/login` | 用户登录 |

### 文章接口

| 方法 | 路径 | 功能 | 权限 |
|------|------|------|------|
| GET | `/api/articles` | 获取文章列表 | 公开 |
| GET | `/api/articles/{id}` | 获取文章详情 | 公开 |
| POST | `/api/articles` | 创建文章 | 需要认证 |
| PUT | `/api/articles/{id}` | 更新文章 | 仅作者 |
| DELETE | `/api/articles/{id}` | 删除文章 | 仅作者 |

## 请求示例

### 1. 用户注册

**请求**:
```json
POST /api/auth/register
Content-Type: application/json

{
  "username": "user1",
  "password": "password123",
  "email": "user1@example.com"
}
```

**响应**:
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": 1,
    "username": "user1",
    "email": "user1@example.com"
  }
}
```

### 2. 用户登录

**请求**:
```json
POST /api/auth/login
Content-Type: application/json

{
  "username": "user1",
  "password": "password123"
}
```

**响应**:
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiJ9...",
    "user": {
      "id": 1,
      "username": "user1",
      "email": "user1@example.com"
    }
  }
}
```

### 3. 创建文章

**请求**:
```json
POST /api/articles
Content-Type: application/json
Authorization: Bearer eyJhbGciOiJIUzI1NiJ9...

{
  "title": "Spring Boot 3 入门指南",
  "content": "Spring Boot 3 是一个现代化的 Java 框架..."
}
```

**响应**:
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": 1,
    "title": "Spring Boot 3 入门指南",
    "content": "Spring Boot 3 是一个现代化的 Java 框架...",
    "authorId": 1,
    "createdAt": "2026-03-29T12:00:00",
    "updatedAt": "2026-03-29T12:00:00"
  }
}
```

## 数据库设计

### `user` 表
| 字段名 | 数据类型 | 约束 | 描述 |
|--------|----------|------|------|
| `id` | `BIGINT` | `PRIMARY KEY AUTO_INCREMENT` | 用户ID |
| `username` | `VARCHAR(50)` | `UNIQUE NOT NULL` | 用户名 |
| `password` | `VARCHAR(100)` | `NOT NULL` | 加密后的密码 |
| `email` | `VARCHAR(100)` | `UNIQUE NOT NULL` | 邮箱 |
| `created_at` | `DATETIME` | `DEFAULT CURRENT_TIMESTAMP` | 创建时间 |
| `updated_at` | `DATETIME` | `DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP` | 更新时间 |

### `article` 表
| 字段名 | 数据类型 | 约束 | 描述 |
|--------|----------|------|------|
| `id` | `BIGINT` | `PRIMARY KEY AUTO_INCREMENT` | 文章ID |
| `title` | `VARCHAR(200)` | `NOT NULL` | 文章标题 |
| `content` | `TEXT` | `NOT NULL` | 文章内容 |
| `author_id` | `BIGINT` | `NOT NULL` | 作者ID |
| `created_at` | `DATETIME` | `DEFAULT CURRENT_TIMESTAMP` | 创建时间 |
| `updated_at` | `DATETIME` | `DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP` | 更新时间 |

## 注意事项

1. 项目使用 JDK 17，确保环境中已安装并配置正确的 JAVA_HOME
2. 首次运行前需创建数据库并配置连接信息
3. 生产环境部署时请修改 JWT 密钥和数据库密码
4. 建议在生产环境中启用 HTTPS

## 许可证

MIT License
