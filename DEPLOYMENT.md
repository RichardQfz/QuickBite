# QuickBite 部署指南

## 🔧 本地开发配置

### 方式1：使用 application-dev.properties（推荐）

1. 复制模板文件：
```bash
cp src/main/resources/application-dev.properties.template src/main/resources/application-dev.properties
```

2. 编辑 `application-dev.properties`，填入你的 MongoDB 连接字符串

3. 启动应用（使用 dev profile）：
```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

### 方式2：使用环境变量

```bash
export MONGODB_URI="mongodb+srv://YOUR_USERNAME:YOUR_PASSWORD@YOUR_CLUSTER.mongodb.net/quickbite"
./mvnw spring-boot:run
```

---

## ☁️ 云端部署

### 部署到 Heroku

1. **创建 Heroku 应用**：
```bash
heroku create quickbite-app
```

2. **配置环境变量**：
```bash
heroku config:set MONGODB_URI="mongodb+srv://YOUR_USERNAME:YOUR_PASSWORD@YOUR_CLUSTER.mongodb.net/quickbite"
```

3. **部署**：
```bash
git push heroku main
```

4. **打开应用**：
```bash
heroku open
```

### 部署到 AWS Elastic Beanstalk

1. **创建应用**：
```bash
eb init -p java-17 quickbite-app
```

2. **创建环境**：
```bash
eb create quickbite-env
```

3. **设置环境变量**：
```bash
eb setenv MONGODB_URI="mongodb+srv://YOUR_USERNAME:YOUR_PASSWORD@YOUR_CLUSTER.mongodb.net/quickbite"
```

4. **部署**：
```bash
eb deploy
```

### 部署到 Azure App Service

1. **创建资源组**：
```bash
az group create --name quickbite-rg --location eastus
```

2. **创建 App Service 计划**：
```bash
az appservice plan create --name quickbite-plan --resource-group quickbite-rg --sku B1 --is-linux
```

3. **创建 Web 应用**：
```bash
az webapp create --resource-group quickbite-rg --plan quickbite-plan --name quickbite-app --runtime "JAVA:17-java17"
```

4. **配置环境变量**：
```bash
az webapp config appsettings set --resource-group quickbite-rg --name quickbite-app --settings MONGODB_URI="mongodb+srv://YOUR_USERNAME:YOUR_PASSWORD@YOUR_CLUSTER.mongodb.net/quickbite"
```

5. **部署**：
```bash
az webapp deployment source config-local-git --name quickbite-app --resource-group quickbite-rg
git push azure main
```

### 部署到 Google Cloud Run

1. **构建 Docker 镜像**：
```bash
gcloud builds submit --tag gcr.io/YOUR_PROJECT_ID/quickbite
```

2. **部署到 Cloud Run**：
```bash
gcloud run deploy quickbite \
  --image gcr.io/YOUR_PROJECT_ID/quickbite \
  --platform managed \
  --region us-central1 \
  --set-env-vars MONGODB_URI="mongodb+srv://YOUR_USERNAME:YOUR_PASSWORD@YOUR_CLUSTER.mongodb.net/quickbite"
```

---

## 🐳 Docker 部署

### 创建 Dockerfile

项目根目录已包含 Dockerfile（如果没有，见下方）

### 构建镜像

```bash
docker build -t quickbite:latest .
```

### 运行容器

```bash
docker run -d \
  -p 8080:8080 \
  -e MONGODB_URI="mongodb+srv://YOUR_USERNAME:YOUR_PASSWORD@YOUR_CLUSTER.mongodb.net/quickbite" \
  --name quickbite-app \
  quickbite:latest
```

### 使用 Docker Compose

创建 `docker-compose.yml`：

```yaml
version: '3.8'
services:
  app:
    build: .
    ports:
      - "8080:8080"
    environment:
      - MONGODB_URI=${MONGODB_URI}
    restart: unless-stopped
```

启动：
```bash
docker-compose up -d
```

---

## 🔒 安全注意事项

### ⚠️ 绝对不要做的事：

1. ❌ 不要将 `application-dev.properties` 提交到 Git
2. ❌ 不要在代码中硬编码密码
3. ❌ 不要将 `.env` 文件提交到 Git
4. ❌ 不要在公开的代码仓库中暴露数据库连接字符串

### ✅ 最佳实践：

1. ✅ 使用环境变量存储敏感信息
2. ✅ 在 `.gitignore` 中排除敏感配置文件
3. ✅ 为不同环境使用不同的数据库
4. ✅ 定期更新数据库密码
5. ✅ 使用云平台的密钥管理服务（如 AWS Secrets Manager, Azure Key Vault）

---

## 📋 环境变量清单

| 变量名 | 说明 | 示例 | 必需 |
|--------|------|------|------|
| `MONGODB_URI` | MongoDB 连接字符串 | `mongodb+srv://user:pass@cluster.mongodb.net/quickbite` | ✅ |
| `SERVER_PORT` | 服务器端口 | `8080` | ❌ (默认8080) |
| `SPRING_PROFILES_ACTIVE` | Spring 配置文件 | `dev`, `prod` | ❌ |

---

## 🚀 快速开始

### 首次设置

```bash
# 1. 克隆项目
git clone <your-repo-url>
cd QuickBite

# 2. 复制配置模板
cp src/main/resources/application-dev.properties.template src/main/resources/application-dev.properties

# 3. 编辑配置文件，填入你的 MongoDB URI
nano src/main/resources/application-dev.properties

# 4. 启动应用
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

### 后续启动

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

或者

```bash
export MONGODB_URI="your_connection_string"
./mvnw spring-boot:run
```
