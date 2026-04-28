# API接口清单文档

## 📋 文档信息

- **项目名称**: ISDN 低代码管理服务
- **API版本**: 1.0.0
- **基础URL**: `http://localhost:8080`
- **API前缀**: `/api/module/res`
- **内容类型**: `application/json`
- **字符编码**: `UTF-8`

---

## 🔗 接口总览

| 序号 | 接口名称 | HTTP方法 | 路径 | 功能描述 |
|------|---------|---------|------|---------|
| 1 | GetModuleResList | GET | /GetModuleResList | 获取所有模板名称列表 |
| 2 | GetModuleResInfo | GET | /GetModuleResInfo | 获取模板详细信息 |
| 3 | CreateModuleResInfo | POST | /CreateModuleResInfo | 创建新模板 |
| 4 | UpdateModuleResInfo | POST | /UpdateModuleResInfo | 更新模板信息 |
| 5 | DownloadModuleZip | GET | /DownloadModuleZip | 下载模板压缩包 |
| 6 | DeleteModuleResInfo | DELETE | /DeleteModuleResInfo | 删除模板 |

---

## 📌 接口详细说明

### 1️⃣ 获取模板列表

#### 基本信息
| 项目 | 内容 |
|------|------|
| **接口名称** | GetModuleResList |
| **HTTP方法** | GET |
| **完整URL** | `GET http://localhost:8080/api/module/res/GetModuleResList` |
| **功能描述** | 获取所有可用模板的名称列表 |
| **认证要求** | 无 |

#### 请求参数
| 参数名 | 参数类型 | 数据类型 | 必填 | 说明 |
|--------|---------|---------|------|------|
| 无 | - | - | - | 此接口无请求参数 |

#### 返回值
| 项目 | 内容 |
|------|------|
| **返回类型** | `List<String>` |
| **HTTP状态码** | 200 (成功) |
| **Content-Type** | `application/json` |

#### 返回数据示例
```json
[
  "basic-form-template",
  "data-table-template",
  "dashboard-template",
  "workflow-template",
  "report-template"
]
```

#### 字段说明
- 返回一个字符串数组，每个元素代表一个模板的名称

#### 错误响应
| 错误代码 | HTTP状态码 | 错误消息 | 说明 |
|---------|-----------|---------|------|
| SYSTEM_ERROR | 500 | 系统内部错误 | 服务器异常 |

#### 使用示例
```bash
curl -X GET http://localhost:8080/api/module/res/GetModuleResList
```

---

### 2️⃣ 获取模板详细信息

#### 基本信息
| 项目 | 内容 |
|------|------|
| **接口名称** | GetModuleResInfo |
| **HTTP方法** | GET |
| **完整URL** | `GET http://localhost:8080/api/module/res/GetModuleResInfo?name={name}` |
| **功能描述** | 根据模板名称获取模板的详细信息 |
| **认证要求** | 无 |

#### 请求参数
| 参数名 | 参数类型 | 数据类型 | 必填 | 说明 |
|--------|---------|---------|------|------|
| name | Query参数 | String | 是 | 模板名称（唯一标识） |

#### 返回值
| 项目 | 内容 |
|------|------|
| **返回类型** | `ModuleResInfo` (对象) |
| **HTTP状态码** | 200 (成功) |
| **Content-Type** | `application/json` |

#### 返回数据示例
```json
{
  "id": 1,
  "version": "1.0.0",
  "name": "basic-form-template",
  "desc": "基础表单模板，包含常用的表单控件和验证规则",
  "fileUrl": "https://example.com/templates/basic-form-template-1.0.0.zip",
  "createTime": 1634567890000,
  "updateTime": 1634567890000
}
```

#### 字段说明
| 字段名 | 数据类型 | 说明 |
|--------|---------|------|
| id | Long | 模板主键ID（自增） |
| version | String | 模板版本号 |
| name | String | 模板名称（唯一标识） |
| desc | String | 模板描述 |
| fileUrl | String | 模板文件下载地址 |
| createTime | Long | 创建时间戳（毫秒） |
| updateTime | Long | 更新时间戳（毫秒） |

#### 错误响应
| 错误代码 | HTTP状态码 | 错误消息 | 说明 |
|---------|-----------|---------|------|
| MODULE_NOT_FOUND | 400 | 模板不存在: {name} | 指定的模板不存在 |
| INVALID_ARGUMENT | 400 | 参数验证失败: 模板名称不能为空 | 模板名称为空 |
| SYSTEM_ERROR | 500 | 系统内部错误 | 服务器异常 |

#### 使用示例
```bash
curl -X GET "http://localhost:8080/api/module/res/GetModuleResInfo?name=basic-form-template"
```

---

### 3️⃣ 创建新模板

#### 基本信息
| 项目 | 内容 |
|------|------|
| **接口名称** | CreateModuleResInfo |
| **HTTP方法** | POST |
| **完整URL** | `POST http://localhost:8080/api/module/res/CreateModuleResInfo` |
| **功能描述** | 创建新的模板信息 |
| **认证要求** | 无 |

#### 请求参数
| 参数名 | 参数类型 | 数据类型 | 必填 | 说明 |
|--------|---------|---------|------|------|
| version | RequestBody | String | 是 | 模板版本号 |
| name | RequestBody | String | 是 | 模板名称（唯一） |
| desc | RequestBody | String | 否 | 模板描述 |
| fileUrl | RequestBody | String | 是 | 模板文件下载地址 |

#### 请求体示例
```json
{
  "version": "1.0.0",
  "name": "new-template",
  "desc": "新模板描述",
  "fileUrl": "https://example.com/templates/new-template-1.0.0.zip"
}
```

#### 返回值
| 项目 | 内容 |
|------|------|
| **返回类型** | `ModuleResInfo` (对象) |
| **HTTP状态码** | 200 (成功) |
| **Content-Type** | `application/json` |

#### 返回数据示例
```json
{
  "id": 6,
  "version": "1.0.0",
  "name": "new-template",
  "desc": "新模板描述",
  "fileUrl": "https://example.com/templates/new-template-1.0.0.zip",
  "createTime": 1634567890000,
  "updateTime": 1634567890000
}
```

#### 错误响应
| 错误代码 | HTTP状态码 | 错误消息 | 说明 |
|---------|-----------|---------|------|
| MODULE_ALREADY_EXISTS | 400 | 模板已存在: {name} | 模板名称已存在 |
| INVALID_ARGUMENT | 400 | 参数验证失败 | 参数不符合要求 |
| SYSTEM_ERROR | 500 | 系统内部错误 | 服务器异常 |

#### 使用示例
```bash
curl -X POST http://localhost:8080/api/module/res/CreateModuleResInfo \
  -H "Content-Type: application/json" \
  -d '{
    "version": "1.0.0",
    "name": "new-template",
    "desc": "新模板描述",
    "fileUrl": "https://example.com/templates/new-template-1.0.0.zip"
  }'
```

---

### 4️⃣ 更新模板信息

#### 基本信息
| 项目 | 内容 |
|------|------|
| **接口名称** | UpdateModuleResInfo |
| **HTTP方法** | POST |
| **完整URL** | `POST http://localhost:8080/api/module/res/UpdateModuleResInfo` |
| **功能描述** | 更新指定模板的信息 |
| **认证要求** | 无 |

#### 请求参数
| 参数名 | 参数类型 | 数据类型 | 必填 | 说明 |
|--------|---------|---------|------|------|
| version | RequestBody | String | 是 | 模板版本号 |
| name | RequestBody | String | 是 | 模板名称（用于定位） |
| desc | RequestBody | String | 否 | 模板描述 |
| fileUrl | RequestBody | String | 是 | 模板文件下载地址 |

#### 请求体示例
```json
{
  "version": "1.0.1",
  "name": "basic-form-template",
  "desc": "更新后的基础表单模板描述",
  "fileUrl": "https://example.com/templates/basic-form-template-1.0.1.zip"
}
```

#### 返回值
| 项目 | 内容 |
|------|------|
| **返回类型** | `ModuleResInfo` (对象) |
| **HTTP状态码** | 200 (成功) |
| **Content-Type** | `application/json` |

#### 返回数据示例
```json
{
  "id": 1,
  "version": "1.0.1",
  "name": "basic-form-template",
  "desc": "更新后的基础表单模板描述",
  "fileUrl": "https://example.com/templates/basic-form-template-1.0.1.zip",
  "createTime": 1634567890000,
  "updateTime": 1634567891000
}
```

#### 错误响应
| 错误代码 | HTTP状态码 | 错误消息 | 说明 |
|---------|-----------|---------|------|
| MODULE_NOT_FOUND | 400 | 模板不存在: {name} | 指定的模板不存在 |
| INVALID_ARGUMENT | 400 | 参数验证失败 | 参数不符合要求 |
| SYSTEM_ERROR | 500 | 系统内部错误 | 服务器异常 |

#### 使用示例
```bash
curl -X POST http://localhost:8080/api/module/res/UpdateModuleResInfo \
  -H "Content-Type: application/json" \
  -d '{
    "version": "1.0.1",
    "name": "basic-form-template",
    "desc": "更新后的基础表单模板描述",
    "fileUrl": "https://example.com/templates/basic-form-template-1.0.1.zip"
  }'
```

---

### 5️⃣ 下载模板压缩包

#### 基本信息
| 项目 | 内容 |
|------|------|
| **接口名称** | DownloadModuleZip |
| **HTTP方法** | GET |
| **完整URL** | `GET http://localhost:8080/api/module/res/DownloadModuleZip?name={name}` |
| **功能描述** | 下载指定模板的ZIP压缩包文件 |
| **认证要求** | 无 |

#### 请求参数
| 参数名 | 参数类型 | 数据类型 | 必填 | 说明 |
|--------|---------|---------|------|------|
| name | Query参数 | String | 是 | 模板名称 |

#### 返回值
| 项目 | 内容 |
|------|------|
| **返回类型** | 文件流 (二进制) |
| **HTTP状态码** | 200 (成功) |
| **Content-Type** | `application/octet-stream` |
| **Content-Disposition** | `attachment; filename="{name}.zip"` |

#### 错误响应
| 错误代码 | HTTP状态码 | 错误消息 | 说明 |
|---------|-----------|---------|------|
| MODULE_NOT_FOUND | 400 | 模板不存在: {name} | 指定的模板不存在 |
| FILE_NOT_FOUND | 400 | 文件不存在 | 模板文件不存在 |
| FILE_DOWNLOAD_FAILED | 400 | 文件下载失败 | 下载过程出错 |
| SYSTEM_ERROR | 500 | 系统内部错误 | 服务器异常 |

#### 使用示例
```bash
curl -X GET "http://localhost:8080/api/module/res/DownloadModuleZip?name=basic-form-template" \
  -o basic-form-template.zip
```

---

### 6️⃣ 删除模板

#### 基本信息
| 项目 | 内容 |
|------|------|
| **接口名称** | DeleteModuleResInfo |
| **HTTP方法** | DELETE |
| **完整URL** | `DELETE http://localhost:8080/api/module/res/DeleteModuleResInfo?name={name}` |
| **功能描述** | 删除指定的模板 |
| **认证要求** | 无 |

#### 请求参数
| 参数名 | 参数类型 | 数据类型 | 必填 | 说明 |
|--------|---------|---------|------|------|
| name | Query参数 | String | 是 | 模板名称 |

#### 返回值
| 项目 | 内容 |
|------|------|
| **返回类型** | 无 (void) |
| **HTTP状态码** | 200 (成功) |
| **Content-Type** | `application/json` |

#### 错误响应
| 错误代码 | HTTP状态码 | 错误消息 | 说明 |
|---------|-----------|---------|------|
| MODULE_NOT_FOUND | 400 | 模板不存在: {name} | 指定的模板不存在 |
| SYSTEM_ERROR | 500 | 系统内部错误 | 服务器异常 |

#### 使用示例
```bash
curl -X DELETE "http://localhost:8080/api/module/res/DeleteModuleResInfo?name=basic-form-template"
```

---

## 🔴 错误响应格式

所有错误响应都遵循以下统一格式：

### 错误响应结构
```json
{
  "code": "ERROR_CODE",
  "message": "错误消息",
  "details": "详细错误信息和堆栈跟踪",
  "timestamp": 1634567890000,
  "path": "/api/module/res/..."
}
```

### 错误响应字段说明
| 字段名 | 数据类型 | 说明 |
|--------|---------|------|
| code | String | 错误代码 |
| message | String | 错误消息 |
| details | String | 详细错误信息和堆栈跟踪 |
| timestamp | Long | 错误发生时间戳（毫秒） |
| path | String | 请求的API路径 |

### 常见错误代码
| 错误代码 | HTTP状态码 | 说明 |
|---------|-----------|------|
| MODULE_NOT_FOUND | 400 | 模板不存在 |
| MODULE_ALREADY_EXISTS | 400 | 模板已存在 |
| INVALID_ARGUMENT | 400 | 参数验证失败 |
| FILE_UPLOAD_FAILED | 400 | 文件上传失败 |
| FILE_DOWNLOAD_FAILED | 400 | 文件下载失败 |
| FILE_NOT_FOUND | 400 | 文件不存在 |
| BUSINESS_ERROR | 400 | 业务异常 |
| SYSTEM_ERROR | 500 | 系统内部错误 |

### 错误响应示例
```json
{
  "code": "MODULE_NOT_FOUND",
  "message": "模板不存在: nonexistent",
  "details": "com.isdn.lowcode.exception.BusinessException: 模板不存在: nonexistent\n\tat com.isdn.lowcode.service.ModuleResService.getModuleResInfo(ModuleResService.java:45)\n...",
  "timestamp": 1634567890000,
  "path": "/api/module/res/GetModuleResInfo"
}
```

---

## 📊 数据模型

### ModuleResInfo 对象

#### 对象结构
```json
{
  "id": 1,
  "version": "1.0.0",
  "name": "template-name",
  "desc": "模板描述",
  "fileUrl": "https://example.com/file.zip",
  "createTime": 1634567890000,
  "updateTime": 1634567890000
}
```

#### 字段详细说明
| 字段名 | 数据类型 | 必填 | 说明 | 约束条件 |
|--------|---------|------|------|---------|
| id | Long | 否 | 主键ID（自增） | 创建时自动生成 |
| version | String | 是 | 模板版本号 | 不能为空 |
| name | String | 是 | 模板名称 | 不能为空，唯一 |
| desc | String | 否 | 模板描述 | 可为空 |
| fileUrl | String | 是 | 模板文件下载地址 | 不能为空 |
| createTime | Long | 否 | 创建时间戳 | 创建时自动生成 |
| updateTime | Long | 否 | 更新时间戳 | 创建和更新时自动生成 |

---

## 🔗 API调用流程

### 典型的模板管理流程

```
1. 获取模板列表
   GET /api/module/res/GetModuleResList
   ↓
2. 获取模板详细信息
   GET /api/module/res/GetModuleResInfo?name={name}
   ↓
3. 下载模板文件
   GET /api/module/res/DownloadModuleZip?name={name}
   ↓
4. 更新模板信息（可选）
   POST /api/module/res/UpdateModuleResInfo
   ↓
5. 删除模板（可选）
   DELETE /api/module/res/DeleteModuleResInfo?name={name}
```

---

## 📝 使用建议

1. **版本管理**: 建议使用语义化版本号（如 1.0.0、1.0.1、2.0.0）
2. **文件URL**: 确保文件URL指向有效的可访问地址
3. **模板名称**: 使用小写字母和连字符（如 basic-form-template）
4. **错误处理**: 前端应该根据错误代码进行相应的处理
5. **超时设置**: 建议为文件下载设置合理的超时时间

---

**文档版本**: 1.0.0
**最后更新**: 2024年
**维护者**: 开发团队

