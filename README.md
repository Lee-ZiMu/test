# 进存销系统 (Purchase-Sales-Stock)

基于 Spring Boot 3 + MyBatis Plus 的进存销管理系统

## 技术栈

- Spring Boot 3.2
- MyBatis Plus 3.5
- MySQL 8
- Spring Security
- JWT

## 功能模块

### 1. 采购管理
- 供应商管理 (增删改查)
- 采购订单创建
- 采购入库确认
- 采购退货

### 2. 销售管理
- 客户管理 (增删改查)
- 销售订单创建
- 销售出库确认
- 销售退货

### 3. 库存管理
- 产品管理 (增删改查)
- 库存查询
- 库存预警

## 快速开始

### 1. 创建数据库

```bash
mysql -u root -p < src/main/resources/schema.sql
```

### 2. 修改配置

编辑 `src/main/resources/application.yml`，修改数据库连接信息：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/pos_db
    username: your_username
    password: your_password
```

### 3. 启动项目

```bash
./mvnw spring-boot:run
```

或打包后运行：

```bash
./mvnw clean package
java -jar target/purchase-sales-stock-1.0.0.jar
```

### 4. 访问系统

- 地址: http://localhost:8080
- 默认账号: admin
- 默认密码: admin123

## API 接口

### 产品管理
- `GET /api/product` - 分页查询产品
- `POST /api/product` - 添加产品
- `PUT /api/product` - 更新产品
- `DELETE /api/product/{id}` - 删除产品

### 供应商管理
- `GET /api/supplier` - 分页查询供应商
- `POST /api/supplier` - 添加供应商
- `PUT /api/supplier` - 更新供应商
- `DELETE /api/supplier/{id}` - 删除供应商

### 客户管理
- `GET /api/customer` - 分页查询客户
- `POST /api/customer` - 添加客户
- `PUT /api/customer` - 更新客户
- `DELETE /api/customer/{id}` - 删除客户

### 采购订单
- `GET /api/purchase` - 分页查询采购订单
- `POST /api/purchase` - 创建采购订单
- `PUT /api/purchase/{id}/receive` - 确认入库

### 销售订单
- `GET /api/sales` - 分页查询销售订单
- `POST /api/sales` - 创建销售订单
- `PUT /api/sales/{id}/ship` - 确认出库

## 项目结构

```
src/main/java/com/example/pos/
├── controller/      # 控制器
├── service/        # 业务逻辑
├── mapper/         # 数据访问
├── entity/        # 实体类
├── dto/           # 数据传输对象
└── config/        # 配置类
```

## License

MIT
