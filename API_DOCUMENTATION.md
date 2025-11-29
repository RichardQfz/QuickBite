# QuickBite API 文档

## 项目概述

QuickBite 是一个为澳大利亚华人小吃摊设计的餐厅点单管理系统后端。

### 核心特性
- ✅ 统一的 API 响应格式（便于前端开发）
- ✅ 分页支持（适合管理后台）
- ✅ WebSocket 实时推送（多厨房 iPad 实时接收订单）
- ✅ 中英双语菜单（适应澳洲市场）
- ✅ 完整的订单状态流转管理
- ✅ 全局异常处理

### 系统角色
- **顾客端**：手机点单
- **厨房端**：iPad 查看和处理订单
- **管理端**：iPad 管理菜品和订单

---

## API 响应格式

### 统一响应结构
所有接口都返回以下格式：

```json
{
  "success": true,
  "data": { ... },
  "message": "Success",
  "timestamp": "2025-11-29T02:00:00Z"
}
```

### 分页响应结构
分页接口返回：

```json
{
  "success": true,
  "data": {
    "content": [ ... ],
    "totalElements": 100,
    "totalPages": 10,
    "currentPage": 0,
    "size": 10,
    "hasNext": true,
    "hasPrevious": false
  },
  "message": "Success",
  "timestamp": "2025-11-29T02:00:00Z"
}
```

---

## 菜单管理 API（管理员）

### 1. 添加新菜品
**POST** `/admin/menu`

**请求体：**
```json
{
  "name": "宫保鸡丁",
  "description": "经典川菜",
  "price": 38.0,
  "category": "主食",
  "imageUrl": "https://example.com/image.jpg"
}
```

**响应：**
```json
{
  "success": true,
  "data": {
    "id": "67890abc",
    "name": "宫保鸡丁",
    "nameEn": null,
    "description": "经典川菜",
    "descriptionEn": null,
    "category": "主食",
    "categoryEn": null,
    "price": 38.0,
    "available": true,
    "imageUrl": "https://example.com/image.jpg",
    "thumbnailUrl": null
  },
  "message": "菜品创建成功",
  "timestamp": "2025-11-29T02:00:00Z"
}
```

### 2. 修改菜品信息
**PUT** `/admin/menu/{id}`

**请求体：**
```json
{
  "name": "宫保鸡丁（改良版）",
  "price": 42.0
}
```

**响应：** 与添加菜品相同

### 3. 删除菜品
**DELETE** `/admin/menu/{id}`

**响应：**
```json
{
  "success": true,
  "data": null,
  "message": "菜品删除成功",
  "timestamp": "2025-11-29T02:00:00Z"
}
```

### 4. 上下架菜品
**PATCH** `/admin/menu/{id}/available?available=true`

**响应：**
```json
{
  "success": true,
  "data": { ... },
  "message": "菜品已上架",
  "timestamp": "2025-11-29T02:00:00Z"
}
```

---

## 点单 API（顾客端）

### 1. 创建订单
**POST** `/orders`

**请求体：**
```json
{
  "items": [
    {
      "menuItemId": "67890abc",
      "quantity": 2
    },
    {
      "menuItemId": "12345def",
      "quantity": 1
    }
  ],
  "tableNumber": "A01",
  "notes": "不要辣"
}
```

**响应：**
```json
{
  "success": true,
  "data": {
    "id": "order123",
    "items": [
      {
        "menuItemId": "67890abc",
        "name": "宫保鸡丁",
        "price": 38.0,
        "quantity": 2,
        "subtotal": 76.0
      }
    ],
    "itemCount": 2,
    "totalPrice": 104.0,
    "status": "PENDING",
    "tableNumber": "A01",
    "notes": "不要辣",
    "createdAt": "2025-11-29T02:00:00Z",
    "updatedAt": "2025-11-29T02:00:00Z"
  },
  "message": "订单创建成功",
  "timestamp": "2025-11-29T02:00:00Z"
}
```

### 2. 查询订单详情
**GET** `/orders/{id}`

**响应：** 与创建订单相同

---

## 厨房系统 API

### 1. 查看待处理订单
**GET** `/kitchen/orders`

查询所有 `PENDING` 和 `PREPARING` 状态的订单

**响应：**
```json
{
  "success": true,
  "data": [
    {
      "id": "order123",
      "items": [ ... ],
      "itemCount": 3,
      "totalPrice": 104.0,
      "status": "PENDING",
      "tableNumber": "A01",
      "createdAt": "2025-11-29T02:00:00Z",
      "updatedAt": "2025-11-29T02:00:00Z"
    }
  ],
  "message": "Success",
  "timestamp": "2025-11-29T02:00:00Z"
}
```

### 2. 更新订单状态
**PATCH** `/kitchen/orders/{id}/status`

**请求体：**
```json
{
  "newStatus": "PREPARING"
}
```

**响应：**
```json
{
  "success": true,
  "data": { ... },
  "message": "订单状态更新成功",
  "timestamp": "2025-11-29T02:00:00Z"
}
```

---

## 管理后台 API

### 1. 查询所有订单（分页 + 筛选）
**GET** `/admin/orders?status=COMPLETED&page=0&size=20`

**查询参数：**
- `status`（可选）：订单状态（PENDING, PREPARING, COMPLETED, CANCELLED）
- `startDate`（可选）：开始时间（ISO 格式）
- `endDate`（可选）：结束时间（ISO 格式）
- `page`（默认 0）：页码
- `size`（默认 20）：每页数量

**响应：**
```json
{
  "success": true,
  "data": {
    "content": [ ... ],
    "totalElements": 156,
    "totalPages": 8,
    "currentPage": 0,
    "size": 20,
    "hasNext": true,
    "hasPrevious": false
  },
  "message": "Success",
  "timestamp": "2025-11-29T02:00:00Z"
}
```

### 2. 取消订单
**PATCH** `/admin/orders/{id}/cancel`

只能取消 `PENDING` 状态的订单

**响应：**
```json
{
  "success": true,
  "data": { ... },
  "message": "订单取消成功",
  "timestamp": "2025-11-29T02:00:00Z"
}
```

### 3. 订单统计数据
**GET** `/admin/stats`

**响应：**
```json
{
  "success": true,
  "data": {
    "todayOrderCount": 45,
    "todayTotalRevenue": 2340.0,
    "orderCountByStatus": {
      "PENDING": 3,
      "PREPARING": 2,
      "COMPLETED": 150,
      "CANCELLED": 1
    },
    "popularItems": {
      "宫保鸡丁": 89,
      "麻婆豆腐": 67,
      "炒饭": 112
    }
  },
  "message": "Success",
  "timestamp": "2025-11-29T02:00:00Z"
}
```

---

## WebSocket 实时推送

### 连接配置
- **WebSocket 端点**：`ws://localhost:8080/ws`
- **使用协议**：STOMP over SockJS

### 订阅主题

#### 1. 厨房订单通知
**订阅主题：** `/topic/kitchen/orders`

当有新订单创建时，所有订阅该主题的厨房 iPad 会收到通知：

```json
{
  "type": "NEW_ORDER",
  "order": {
    "id": "order123",
    "items": [ ... ],
    "totalPrice": 104.0,
    "status": "PENDING",
    "tableNumber": "A01",
    "createdAt": "2025-11-29T02:00:00Z"
  },
  "timestamp": "2025-11-29T02:00:00Z"
}
```

#### 2. 订单状态更新通知
**订阅主题：** `/topic/orders/status`

当订单状态发生变化时，所有客户端会收到通知：

```json
{
  "type": "ORDER_STATUS_UPDATED",
  "orderId": "order123",
  "oldStatus": "PENDING",
  "newStatus": "PREPARING",
  "order": { ... },
  "timestamp": "2025-11-29T02:00:00Z"
}
```

### 前端连接示例（JavaScript）

```javascript
// 使用 SockJS + STOMP
const socket = new SockJS('http://localhost:8080/ws');
const stompClient = Stomp.over(socket);

stompClient.connect({}, function(frame) {
  console.log('连接成功:', frame);

  // 订阅厨房订单通知
  stompClient.subscribe('/topic/kitchen/orders', function(message) {
    const notification = JSON.parse(message.body);
    console.log('新订单:', notification.order);
    // 更新 UI...
  });

  // 订阅订单状态更新
  stompClient.subscribe('/topic/orders/status', function(message) {
    const notification = JSON.parse(message.body);
    console.log('订单状态更新:', notification);
    // 更新 UI...
  });
});
```

---

## 订单状态流转规则

```
PENDING (待处理)
    ↓
PREPARING (制作中)  或  CANCELLED (已取消)
    ↓
COMPLETED (已完成)
```

**状态流转限制：**
- `PENDING` → 可转为 `PREPARING` 或 `CANCELLED`
- `PREPARING` → 只能转为 `COMPLETED`
- `COMPLETED` / `CANCELLED` → 终态，无法再变更

---

## 错误处理

### 错误响应格式
```json
{
  "success": false,
  "data": null,
  "message": "菜品不存在：67890abc",
  "timestamp": "2025-11-29T02:00:00Z"
}
```

### HTTP 状态码
- `200 OK` - 成功
- `201 Created` - 创建成功
- `400 Bad Request` - 客户端错误（参数错误、业务逻辑错误）
- `500 Internal Server Error` - 服务器错误

---

## 数据库设计

### MenuItem（菜品）
```javascript
{
  "_id": "67890abc",
  "name": "宫保鸡丁",
  "nameEn": "Kung Pao Chicken",
  "description": "经典川菜",
  "descriptionEn": "Classic Sichuan dish",
  "category": "主食",
  "categoryEn": "Main Course",
  "price": 38.0,
  "available": true,
  "imageUrl": "https://...",
  "thumbnailUrl": "https://..."
}
```

### Order（订单）
```javascript
{
  "_id": "order123",
  "items": [
    {
      "menuItemId": "67890abc",
      "name": "宫保鸡丁",
      "price": 38.0,
      "quantity": 2,
      "subtotal": 76.0
    }
  ],
  "totalPrice": 104.0,
  "status": "PENDING",
  "tableNumber": "A01",
  "notes": "不要辣",
  "createdAt": ISODate("2025-11-29T02:00:00Z"),
  "updatedAt": ISODate("2025-11-29T02:00:00Z")
}
```

---

## 技术栈

- **Spring Boot 4.0**
- **MongoDB Atlas**（云数据库）
- **WebSocket + STOMP**（实时推送）
- **Lombok**（简化代码）
- **Spring Data MongoDB**（数据访问层）
- **Spring Security**（已配置为开发模式，允许所有请求）

---

## 启动项目

```bash
# 1. 确保 MongoDB Atlas 连接配置正确
# 在 src/main/resources/application.properties 中配置

# 2. 编译项目
./mvnw clean compile

# 3. 启动项目
./mvnw spring-boot:run
```

服务将在 `http://localhost:8080` 启动

---

## 下一步开发计划

- [ ] 前端开发（顾客点单页面、厨房管理页面、管理后台）
- [ ] 简化的用户认证系统
- [ ] 基于角色的访问控制（CUSTOMER, KITCHEN, ADMIN）
- [ ] 订单打印功能
- [ ] 数据备份和恢复
- [ ] 性能优化和压力测试
