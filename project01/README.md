# 检查申请接口文档

## 项目概述
本项目是一个基于 Spring Boot 的 RESTful API 服务，用于接收第三方系统推送的检查申请信息，并将这些信息存储到 MySQL 数据库中。

## 技术栈
- Java 11+
- Spring Boot 2.7.18
- Spring Data JPA
- MySQL 8.0
- Lombok
- Maven

## 快速开始

### 1. 数据库配置
确保 MySQL 数据库已安装并运行，然后执行以下操作：

```sql
-- 创建数据库
CREATE DATABASE IF NOT EXISTS inspection_db 
DEFAULT CHARACTER SET utf8mb4 
DEFAULT COLLATE utf8mb4_unicode_ci;
```

或者执行项目中的 `schema.sql` 文件。

### 2. 修改配置文件
根据需要修改 `src/main/resources/application.properties` 中的数据库连接配置：

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/inspection_db?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=Szhb@2026...
```

### 3. 编译项目
```bash
cd /workspace/project01
mvn clean package
```

### 4. 运行应用
```bash
java -jar target/project01-1.0-SNAPSHOT.jar
```

或者使用 Maven 运行：
```bash
mvn spring-boot:run
```

## API 接口

### 1. 接收检查申请
**接口地址**: `POST /api/inspection/application`

**请求头**:
```
Content-Type: application/json
```

**请求体示例**:
```json
{
    "applicationNo": "APP20260327001",
    "applicantName": "张三",
    "contactInfo": "13800138000",
    "inspectionType": "体检",
    "inspectionItem": "血常规、尿常规、心电图",
    "appointmentTime": "2026-03-28T10:00:00",
    "remark": "需要空腹检查"
}
```

**成功响应**:
```json
{
    "code": 200,
    "message": "success",
    "data": {
        "id": 1,
        "applicationNo": "APP20260327001",
        "applicantName": "张三",
        "contactInfo": "13800138000",
        "inspectionType": "体检",
        "inspectionItem": "血常规、尿常规、心电图",
        "appointmentTime": "2026-03-28T10:00:00",
        "status": 0,
        "remark": "需要空腹检查",
        "createTime": "2026-03-27T10:00:00",
        "updateTime": "2026-03-27T10:00:00"
    }
}
```

**失败响应** (申请编号已存在):
```json
{
    "code": 400,
    "message": "申请编号已存在：APP20260327001",
    "data": null
}
```

### 2. 健康检查
**接口地址**: `GET /api/inspection/health`

**响应**:
```json
{
    "code": 200,
    "message": "success",
    "data": "服务运行正常"
}
```

## 数据模型

### InspectionApplication (检查申请表)
| 字段名 | 类型 | 说明 |
|--------|------|------|
| id | BIGINT | 主键 ID |
| applicationNo | VARCHAR(64) | 申请编号（唯一） |
| applicantName | VARCHAR(100) | 申请人姓名 |
| contactInfo | VARCHAR(50) | 联系方式 |
| inspectionType | VARCHAR(50) | 检查类型 |
| inspectionItem | VARCHAR(255) | 检查项目描述 |
| appointmentTime | DATETIME | 预约时间 |
| status | INT | 状态：0-待处理，1-处理中，2-已完成，3-已取消 |
| remark | VARCHAR(500) | 备注信息 |
| createTime | DATETIME | 创建时间 |
| updateTime | DATETIME | 更新时间 |

## 注意事项
1. 申请编号（applicationNo）必须唯一，重复提交会返回错误
2. 所有时间字段请使用 ISO 8601 格式：`yyyy-MM-dd'T'HH:mm:ss`
3. 服务默认端口为 8080，可在 application.properties 中修改
