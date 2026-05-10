# 登录系统 Demo

一个简单的前后端分离登录系统练习项目。

## 技术栈

### 前端
- Vue 2.7 + Vue Router 3
- Axios（HTTP 请求）
- LocalStorage（登录状态存储）

### 后端
- Spring Boot 3.2
- MyBatis
- MySQL 8.0

### 部署
- Docker + Docker Compose

## 项目结构

```
├── frontend/                # 前端项目
│   ├── src/
│   │   ├── api/            # API 接口
│   │   ├── router/         # 路由配置
│   │   ├── views/          # 页面组件
│   │   ├── App.vue
│   │   └── main.js
│   ├── public/
│   ├── Dockerfile
│   ├── nginx.conf
│   ├── package.json
│   └── vue.config.js
├── backend/                 # 后端项目
│   ├── src/main/java/com/demo/
│   │   ├── controller/     # 控制器层
│   │   ├── service/        # 服务层
│   │   ├── mapper/         # 数据访问层
│   │   ├── pojo/           # 实体类
│   │   └── LoginDemoApplication.java
│   ├── src/main/resources/
│   │   └── application.yml
│   ├── Dockerfile
│   └── pom.xml
├── db/                      # 数据库
│   └── init.sql            # 初始化脚本
├── docker-compose.yml       # Docker Compose 配置
└── README.md
```

## Docker Compose 一键启动

### 前置要求

- 安装 Docker Desktop（包含 Docker 和 Docker Compose）
- 确保 8081、8080、3306 端口未被占用

### 启动服务

```bash
# 进入项目根目录
cd taskId568

# 构建并启动所有服务
docker compose up --build

# 或者后台运行
docker compose up --build -d
```

### 访问地址

| 服务 | 地址 |
|------|------|
| 前端页面 | http://localhost:8081 |
| 后端 API | http://localhost:8080 |
| MySQL | localhost:3306 |

### 停止服务

```bash
# 停止所有服务
docker compose down

# 停止并删除数据卷（清除数据库数据）
docker compose down -v
```

## API 接口

### 用户注册

```
POST /api/user/register
Content-Type: application/json

{
  "username": "testuser",
  "password": "123456"
}
```

响应：
```json
{
  "code": 200,
  "message": "success",
  "data": "注册成功"
}
```

### 用户登录

```
POST /api/user/login
Content-Type: application/json

{
  "username": "testuser",
  "password": "123456"
}
```

响应：
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": 1,
    "username": "testuser"
  }
}
```

## 数据库设计

### user 用户表

| 字段 | 类型 | 说明 |
|------|------|------|
| id | BIGINT | 自增主键 |
| username | VARCHAR(50) | 用户名（唯一） |
| password | VARCHAR(100) | 密码（明文） |

## 默认测试账号

- 用户名：admin
- 密码：123456

## 注意事项

1. 本项目仅用于学习练习，密码采用明文存储，不要用于生产环境
2. 没有使用安全框架，登录状态仅存储在浏览器 LocalStorage
3. 第一次启动可能需要几分钟构建镜像
