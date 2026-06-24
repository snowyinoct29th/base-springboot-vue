# 管理系统底座 (SpringBoot 3 + Vue 3)

基于 SpringBoot 3 + Vue 3 + Element Plus 的后台管理系统模板，开箱即用。

## 技术栈

| 层级 | 技术 |
|------|------|
| 后端框架 | SpringBoot 3.2 + Java 17 |
| ORM | MyBatis-Plus 3.5 |
| 数据库 | MySQL 8.0 + Redis 7 |
| 认证 | JWT + Spring Security |
| API文档 | Knife4j (OpenAPI 3) |
| 前端框架 | Vue 3 + TypeScript + Vite 5 |
| UI组件 | Element Plus |
| 图表 | ECharts 5 |
| 部署 | Docker Compose 一键启动 |

## 功能模块

- 用户认证（登录/注册/退出/JWT续期）
- RBAC权限（用户-角色-菜单三级关联）
- 用户管理（CRUD + 分配角色）
- 角色管理（CRUD + 分配菜单权限）
- 菜单管理（树形结构 + 动态渲染）
- 操作日志（AOP自动记录）
- 文件上传（本地存储）
- 数据大屏（ECharts统计图表）

## 快速启动

### 方式一：Docker 一键部署（推荐）

```bash
git clone https://github.com/snowyinoct29th/base-springboot-vue.git
cd base-springboot-vue
chmod +x setup.sh
./setup.sh
```

启动后访问：
- 前端：http://localhost
- API文档：http://localhost:8080/doc.html
- 账号：admin / admin123

### 方式二：本地开发

**环境要求：** JDK 17+, Maven 3.8+, Node.js 18+, MySQL 8, Redis

```bash
# 1. 启动MySQL和Redis（或用Docker）
docker compose up mysql redis -d

# 2. 后端
cd backend
mvn spring-boot:run

# 3. 前端
cd frontend
npm install
npm run dev
```

访问 http://localhost:5173

## 项目结构

```
├── backend/                 # SpringBoot 后端
│   ├── src/main/java/com/app/
│   │   ├── common/          # 统一响应、异常处理、基类
│   │   ├── config/          # Security、MyBatis、Redis等配置
│   │   └── module/          # 业务模块
│   │       ├── auth/        # JWT认证
│   │       ├── user/        # 用户管理
│   │       ├── role/        # 角色权限
│   │       ├── menu/        # 菜单管理
│   │       ├── log/         # 操作日志
│   │       └── file/        # 文件上传
│   └── pom.xml
├── frontend/                # Vue 3 前端
│   ├── src/
│   │   ├── views/           # 页面
│   │   ├── layout/          # 布局
│   │   ├── store/           # 状态管理
│   │   ├── api/             # 接口定义
│   │   └── utils/           # 工具函数
│   └── package.json
├── sql/init.sql             # 数据库初始化
├── docker-compose.yml       # 一键部署
└── setup.sh                 # 启动脚本
```

## 项目亮点

1. **JWT + Redis 双重Token管理** — 支持主动踢下线和Token续期
2. **AOP + 自定义注解实现操作日志** — 零侵入业务代码，自动记录操作人/IP/耗时
3. **RBAC动态菜单** — 根据用户角色动态渲染侧边栏，按钮级权限控制
4. **Docker Compose一键部署** — 含健康检查和启动顺序依赖，首次启动自动建表
5. **黑金商务风UI** — 自定义Element Plus暗色主题，ECharts统一配色

## 默认账号

| 账号 | 密码 | 角色 |
|------|------|------|
| admin | admin123 | 超级管理员 |
| user01 | admin123 | 普通用户 |
