# 志愿服务管理平台

## 项目简介

本项目是一个基于 Spring Boot + Vue 的志愿服务活动管理系统，旨在为志愿服务组织提供便捷的管理工具，提高志愿服务活动的组织效率。

## 技术栈

### 后端
- Java 1.8
- Spring Boot 2.7.14
- MyBatis-Plus 3.5.3.1
- MySQL 8.0
- JWT 认证
- Hutool 工具库

### 前端
- Vue 2.6.14
- Element UI 2.15.13
- Vue Router 3.5.1
- Vuex 3.6.2
- Axios 1.4.0

## 功能模块

### 用户端功能
1. **用户注册登录**：支持志愿者注册和登录
2. **志愿活动浏览**：查看所有志愿活动信息
3. **活动报名**：在线报名参加志愿活动
4. **活动签到**：参与活动时进行签到
5. **个人中心**：管理个人信息，修改密码
6. **志愿统计**：查看个人志愿时长和参与活动次数
7. **排行榜**：查看志愿者服务时长排名
8. **志愿证书**：生成个人志愿服务证书

### 管理员功能
1. **用户管理**：管理系统用户信息
2. **活动管理**：发布、编辑、删除志愿活动
3. **报名管理**：审核志愿者报名申请
4. **签到管理**：查看活动签到记录
5. **公告管理**：发布系统公告通知

## 项目结构

```
volunteer-service/
├── volunteer-service-backend/          # 后端项目
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/volunteer/
│   │   │   │   ├── config/            # 配置类
│   │   │   │   ├── controller/        # 控制器
│   │   │   │   ├── entity/            # 实体类
│   │   │   │   ├── mapper/            # Mapper接口
│   │   │   │   ├── service/           # 服务层
│   │   │   │   ├── util/              # 工具类
│   │   │   │   ├── common/            # 公共类
│   │   │   │   └── interceptor/       # 拦截器
│   │   │   └── resources/
│   │   │       ├── application.yml    # 配置文件
│   │   │       └── database.sql       # 数据库脚本
│   │   └── pom.xml                    # Maven配置
│   └── VolunteerServiceApplication.java
│
└── volunteer-service-frontend/         # 前端项目
    ├── public/
    ├── src/
    │   ├── api/                       # API接口
    │   ├── assets/                    # 静态资源
    │   ├── router/                    # 路由配置
    │   ├── store/                     # Vuex状态管理
    │   ├── utils/                     # 工具类
    │   ├── views/                     # 页面组件
    │   │   ├── admin/                 # 管理员页面
    │   │   ├── Home.vue               # 首页
    │   │   ├── Login.vue              # 登录页
    │   │   ├── Register.vue           # 注册页
    │   │   └── ...
    │   ├── App.vue
    │   └── main.js
    ├── package.json
    └── vue.config.js
```

## 安装部署

### 1. 数据库配置

1. 创建 MySQL 数据库
2. 执行 `volunteer-service-backend/src/main/resources/database.sql` 脚本初始化数据库
3. 修改 `application.yml` 中的数据库连接信息

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/volunteer_service
    username: root
    password: root
```

### 2. 后端启动

1. 使用 IDEA 打开后端项目 `volunteer-service-backend`
2. 等待 Maven 依赖下载完成
3. 运行 `VolunteerServiceApplication.java` 主类
4. 后端服务将在 `http://localhost:8080` 启动

### 3. 前端启动

1. 进入前端项目目录
```bash
cd volunteer-service-frontend
```

2. 安装依赖
```bash
npm install
```

3. 启动开发服务器
```bash
npm run serve
```

4. 前端服务将在 `http://localhost:8081` 启动

## 默认账号

### 管理员账号
- 用户名：admin
- 密码：admin123

### 志愿者账号
- 用户名：zhangsan / lisi / wangwu / zhaoliu
- 密码：123456

## 数据库说明

系统使用单一数据库 `volunteer_service`，包含以下数据表：

- `user` - 用户表
- `activity` - 志愿活动表
- `registration` - 活动报名表
- `check_in` - 签到表
- `announcement` - 公告表

所有表均已预置示例数据，可直接使用。

## 注意事项

1. 确保 MySQL 服务已启动
2. 确保 8080 和 8081 端口未被占用
3. Node.js 版本建议 14.x 或以上
4. JDK 版本为 1.8

## 开发说明

- 后端接口统一前缀：`/api`
- 前端通过代理访问后端接口
- 使用 JWT 进行身份认证
- 密码使用 MD5 加密存储

## 联系方式

如有问题，请联系开发者。
