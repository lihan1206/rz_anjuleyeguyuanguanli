# 安居乐业雇员管理系统

## 技术栈
- Frontend: React + TypeScript + Vite + Ant Design + Recharts
- Backend: Spring Boot + Spring MVC + Spring Data JPA + Spring Security + JWT
- Database: MySQL 8.0

## 启动指南
1. 确保 Docker Desktop 已启动。
2. 在根目录执行 `docker compose up --build`。
3. 等待数据库、后端、前端全部启动完成。

## 服务地址
- 前端: http://localhost:3000
- 后端接口: http://localhost:8080/api
- 后端健康检查: http://localhost:8080/actuator/health
- 数据库: localhost:3307

## 演示账号
- 管理员: `admin / 123456`
- 人事: `hr / 123456`

## 功能模块
- 登录认证
- 员工信息管理
- 合同管理
- 薪资管理
- 考勤管理
- 住房补贴管理
- 统计报表
