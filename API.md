# Spring Login System — REST API 文档

> 前后端分离架构，基础地址：`http://localhost:8080`  
> 除注册、登录、健康检查外，其余接口需在 Header 携带 Token。

## 统一响应格式

```json
{
  "code": 200,
  "message": "success",
  "data": { }
}
```

| code | 说明 |
|------|------|
| 200 | 成功 |
| 400 | 请求参数 / 业务错误 |
| 401 | 未登录或 Token 无效 |
| 500 | 服务器错误 |

## 认证方式

登录成功后返回 `token`，后续请求携带：

```
Authorization: Bearer <token>
```

---

## 1. 健康检查

### `GET /api/health`

无需认证。

**响应示例：**

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "status": "UP",
    "service": "spring-login-system"
  }
}
```

---

## 2. 用户注册

### `POST /api/auth/register`

**Content-Type:** `application/json`

**请求体：**

```json
{
  "username": "zhangsan",
  "password": "123456"
}
```

| 字段 | 类型 | 必填 | 说明 |
|------|------|------|------|
| username | string | 是 | 3-50 字符 |
| password | string | 是 | 6-50 字符 |

**成功响应：**

```json
{
  "code": 200,
  "message": "注册成功",
  "data": {
    "username": "zhangsan"
  }
}
```

---

## 3. 用户登录

### `POST /api/auth/login`

**Content-Type:** `application/json`

**请求体：**

```json
{
  "username": "zhangsan",
  "password": "123456"
}
```

**成功响应：**

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "username": "zhangsan",
    "token": "a1b2c3d4e5f6..."
  }
}
```

---

## 4. 退出登录

### `POST /api/auth/logout`

**需要认证**

**成功响应：**

```json
{
  "code": 200,
  "message": "已退出登录",
  "data": null
}
```

---

## 5. 当前用户

### `GET /api/auth/me`

**需要认证**

**成功响应：**

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "username": "zhangsan"
  }
}
```

---

## 6. 库存预警（Excel 分析）

### `POST /api/inventory/analyze`

**需要认证**

**Content-Type:** `multipart/form-data`

| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| file | file | 是 | Excel 文件 (.xlsx / .xls) |

**Excel 列顺序：** 商品名称 | 货架库存 | 仓库库存

**预警规则：** 货架库存 < 20 → `needRestock: true`，`alertMessage: "需要补货"`

**成功响应：**

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "items": [
      {
        "productName": "矿泉水",
        "shelfStock": 15,
        "warehouseStock": 200,
        "needRestock": true,
        "alertMessage": "需要补货"
      }
    ],
    "totalCount": 3,
    "lowStockCount": 2,
    "normalStockCount": 1,
    "avgShelfStock": 22.5,
    "totalWarehouseStock": 430,
    "threshold": 20,
    "chartLabels": ["矿泉水", "方便面"],
    "shelfStocks": [15, 35],
    "warehouseStocks": [200, 150]
  }
}
```

---

## 7. OCR 图片识别

### `POST /api/ocr/recognize`

**需要认证**

**Content-Type:** `multipart/form-data`

| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| file | file | 是 | 图片 (.jpg / .jpeg / .png) |

**成功响应：**

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "fileName": "test.png",
    "imageDataUri": "data:image/png;base64,iVBORw0KG...",
    "recognizedText": "识别出的文字内容",
    "fileSizeBytes": 102400,
    "fileSizeDisplay": "100.0 KB",
    "textLineCount": 5
  }
}
```

---

## 跨域 CORS

已配置 `/api/**`：

- 允许所有来源（`allowedOriginPatterns: *`）
- 允许方法：`GET, POST, PUT, DELETE, OPTIONS`
- 允许携带凭证：`allowCredentials: true`
- 暴露 Header：`Authorization`

前端示例（fetch）：

```javascript
const res = await fetch('http://localhost:8080/api/auth/login', {
  method: 'POST',
  headers: { 'Content-Type': 'application/json' },
  body: JSON.stringify({ username: 'test', password: '123456' })
});
const { data } = await res.json();
localStorage.setItem('token', data.token);

// 带 Token 请求
await fetch('http://localhost:8080/api/inventory/analyze', {
  method: 'POST',
  headers: { 'Authorization': 'Bearer ' + data.token },
  body: formData
});
```

---

## 错误响应示例

```json
{
  "code": 400,
  "message": "用户名已存在",
  "data": null
}
```

```json
{
  "code": 401,
  "message": "未登录或 Token 无效",
  "data": null
}
```

---

## 启动

```bash
cd d:\spring-login-system
mvn spring-boot:run
```

默认端口：`8080`
