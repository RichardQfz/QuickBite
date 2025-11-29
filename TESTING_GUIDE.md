# QuickBite 测试指南

## ✅ 系统状态

**后端服务器:** `http://localhost:8080`
**数据库:** MongoDB Atlas 已连接
**WebSocket:** 实时消息推送已启用
**Spring Security:** 已禁用认证（开发环境）

## 📊 数据库当前数据

### 菜品列表 (5个)
- 宫保鸡丁 (Kung Pao Chicken) - ¥38 ✅ 已上架
- 麻婆豆腐 (Mapo Tofu) - ¥28 ✅ 已上架
- 可乐 (Cola) - ¥5 ✅ 已上架
- 红烧肉 (Braised Pork) - ¥48 ❌ 已下架（售罄）
- 炒饭 (Fried Rice) - ¥18 ✅ 已上架

### 现有订单 (3个)
- PENDING: 桌号 A01, ¥81 (2x 宫保鸡丁, 1x 可乐, 备注：不要辣)
- COMPLETED: 桌号 A01, ¥5 (1x 可乐)
- CANCELLED: 桌号 B02, ¥38 (1x 宫保鸡丁)

## MongoDB 配置

### 选项 1：使用 MongoDB Atlas（推荐）

1. 登录 [MongoDB Atlas](https://www.mongodb.com/cloud/atlas)
2. 获取连接字符串（类似：`mongodb+srv://username:password@cluster.mongodb.net/quickbite`）
3. 设置环境变量：
   ```bash
   export MONGODB_URI="你的MongoDB Atlas连接字符串"
   ./mvnw spring-boot:run
   ```

### 选项 2：使用本地 MongoDB

1. 安装 MongoDB：
   ```bash
   # macOS
   brew install mongodb-community
   brew services start mongodb-community

   # 或使用 Docker
   docker run -d -p 27017:27017 --name mongodb mongo:latest
   ```

2. 启动项目：
   ```bash
   ./mvnw spring-boot:run
   ```

## 🚀 快速启动

### 方式1：使用 application-dev.properties（推荐）

配置文件已经创建好，直接启动即可：

```bash
cd /Users/yang/Documents/QuickBite
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

### 方式2：使用环境变量

```bash
cd /Users/yang/Documents/QuickBite
export MONGODB_URI="mongodb+srv://QuickBiteAdmin:Jj5521693@cluster0.q5ulrxs.mongodb.net/quickbite?retryWrites=true&w=majority&appName=Cluster0"
./mvnw spring-boot:run
```

> **注意**：配置文件 `application-dev.properties` 已加入 `.gitignore`，不会被提交到代码仓库，保护你的数据库密码安全。

### 2. 等待服务器启动
看到以下日志表示启动成功：
```
Started QuickBiteApplication in 0.8 seconds
数据库已有数据，跳过初始化。当前菜品数量：5
Tomcat started on port 8080 (http)
BrokerAvailabilityEvent[available=true] - WebSocket 已启动
```

### 3. 访问系统
打开浏览器访问：`http://localhost:8080`

## 测试步骤

### 1. 访问主页
打开浏览器访问：`http://localhost:8080`

你会看到三个选项：
- 📱 顾客点单
- 👨‍🍳 厨房系统
- ⚙️ 管理后台

### 2. 测试顾客点单
1. 点击"顾客点单"
2. 浏览菜单（需要数据库）
3. 选择菜品，点击 + 按钮
4. 点击"确认下单"
5. 输入桌号（例如：A01）
6. 提交订单

### 3. 测试厨房系统（实时更新）
1. **打开两个浏览器窗口**
2. 在窗口1打开：`http://localhost:8080/kitchen.html`
3. 在窗口2打开：`http://localhost:8080/customer.html`
4. 在窗口2（顾客端）创建订单
5. **观察窗口1（厨房端）实时显示新订单** ← 这是 WebSocket 实时推送功能！
6. 点击"开始制作"或"完成订单"按钮
7. 观察订单状态更新

### 4. 测试管理后台
访问：`http://localhost:8080/admin.html`

功能：
- **数据统计**：今日订单、营业额、各状态订单数
- **菜单管理**：添加、编辑、删除、上下架菜品
- **订单管理**：查看所有订单（支持分页）、取消订单

## 测试 WebSocket 实时推送

### 方案 A：多窗口测试
1. 打开 3 个浏览器窗口：
   - 窗口1：顾客点单 (`/customer.html`)
   - 窗口2：厨房系统 (`/kitchen.html`)
   - 窗口3：厨房系统 (`/kitchen.html`) - 第二个厨房 iPad

2. 在窗口1创建订单
3. 观察窗口2和窗口3**同时**收到新订单通知

4. 在窗口2点击"开始制作"
5. 观察窗口3**实时更新**订单状态

### 方案 B：使用浏览器开发者工具
1. 打开厨房系统页面
2. 按 F12 打开开发者工具
3. 切换到 Console 标签
4. 在另一个窗口创建订单
5. 观察 Console 输出：
   ```
   WebSocket 连接成功
   收到新订单通知: {...}
   🔔 新订单到达！
   ```

## API 测试（使用 curl）

### 创建订单
```bash
curl -X POST http://localhost:8080/orders \
  -H "Content-Type: application/json" \
  -d '{
    "items": [
      {"menuItemId": "菜品ID", "quantity": 2}
    ],
    "tableNumber": "A01",
    "notes": "不要辣"
  }'
```

### 查看待处理订单
```bash
curl http://localhost:8080/kitchen/orders
```

### 更新订单状态
```bash
curl -X PATCH http://localhost:8080/kitchen/orders/{订单ID}/status \
  -H "Content-Type: application/json" \
  -d '{"newStatus": "PREPARING"}'
```

## 预期结果

### ✅ 正常情况
- 顾客点单后，厨房系统**立即**收到新订单通知（无需刷新）
- 厨房更新订单状态后，所有连接的客户端**实时**看到更新
- 管理后台可以实时查看统计数据
- 分页功能正常工作
- 中英双语菜单显示正确

### ❌ 如果出现问题
1. **WebSocket 连接失败**：检查浏览器 Console，确认连接状态
2. **订单不显示**：确认 MongoDB 已连接并有测试数据
3. **实时更新不工作**：刷新页面重新建立 WebSocket 连接
4. **端口 8080 被占用**：
   ```bash
   # 查找占用端口的进程
   lsof -i :8080

   # 杀掉占用端口的进程
   kill -9 <PID>

   # 或者修改 application.properties 中的端口号
   server.port=8081
   ```
5. **MongoDB 连接失败**：
   - 检查环境变量是否正确设置
   - 确认网络连接正常
   - 验证 MongoDB Atlas 连接字符串
6. **API 返回 500 错误**：
   - 检查后端控制台日志
   - 确认所有依赖已正确加载
   - 验证数据格式是否正确

## 功能清单

- [x] 统一 API 响应格式
- [x] 分页支持
- [x] 中英双语菜单
- [x] WebSocket 实时推送
- [x] 新订单广播（厨房）
- [x] 状态更新广播（所有客户端）
- [x] 订单状态流转验证
- [x] 菜单管理（增删改查）
- [x] 订单管理（查询、取消）
- [x] 数据统计

## 📡 API 端点参考

### 菜单管理
- `GET /admin/menu` - 获取所有菜品（包括下架的）
- `POST /admin/menu` - 添加新菜品
- `PUT /admin/menu/{id}` - 更新菜品信息
- `DELETE /admin/menu/{id}` - 删除菜品
- `PATCH /admin/menu/{id}/available?available=true` - 上下架菜品

### 订单管理
- `POST /orders` - 创建订单
- `GET /kitchen/orders` - 获取待处理订单（PENDING + PREPARING）
- `PATCH /kitchen/orders/{id}/status` - 更新订单状态
- `GET /admin/orders?page=0&size=20&status=PENDING` - 分页查询订单
- `PATCH /admin/orders/{id}/cancel` - 取消订单
- `GET /admin/stats` - 获取统计数据

### WebSocket 端点
- 连接: `ws://localhost:8080/ws`
- 订阅新订单: `/topic/kitchen/orders`
- 订阅状态更新: `/topic/orders/status`

## 🎯 下一步

系统已完全可用，可以开始测试所有功能！

重启电脑后记得：
1. 设置 MONGODB_URI 环境变量
2. 启动服务器：`./mvnw spring-boot:run`
3. 打开浏览器访问 `http://localhost:8080`
