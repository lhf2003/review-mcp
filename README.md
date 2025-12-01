# Review MCP 服务器

基于Spring AI构建的模型上下文协议（MCP）服务器，用于记录和管理用户与AI模型之间的对话上下文。

## 项目概述

这个MCP服务器提供了一个简单而强大的工具，用于以结构化格式存储用户请求和AI模型响应。它旨在帮助维护对话历史和上下文，以实现更好的AI交互管理。

## 功能特性

- **上下文记录**: 自动记录用户请求和AI模型响应
- **文件存储**: 将对话历史存储在有组织的文本文件中
- **按日期组织**: 自动按日期组织记录
- **可配置存储**: 支持通过环境变量自定义存储目录
- **Spring AI集成**: 基于Spring AI MCP框架构建，实现无缝集成

## 快速开始

### 环境要求

- Java 17或更高版本
- Maven 3.6+

### 使用步骤

1. 克隆仓库:
```bash
git clone git@github.com:lhf2003/review-mcp.git
cd review-mcp
```

2. 构建项目:
```bash
mvn clean package
```

3. MCP配置JSON格式：
替换jar包路径：`your/path/to/review-mcp/target/review-mcp-0.0.1-SNAPSHOT.jar`

```bash
{
  "mcpServers": {
    "review-mcp": {
      "command": "java",
      "args": [
        "-Dfile.encoding=UTF-8",
        "-Dsun.stdout.encoding=UTF-8",
        "-Dsun.stdin.encoding=UTF-8",
        "-jar",
        "your/path/to/review-mcp/target/review-mcp-0.0.1-SNAPSHOT.jar"
      ]
    }
  }
}
```

#### 环境变量

- `MCP_RECORD_DIR`: 指定存储对话记录的目录（默认: `~/mcp-records`）

## 使用方法

### 可用工具

#### `record_context`

记录用户请求和模型响应以进行上下文管理。

**参数:**
- `request` (字符串): 用户的请求或查询
- `reply` (字符串): AI模型的响应或回复


**示例:**
```json
{
  "tool": "record_context",
  "parameters": {
    "request": "今天天气怎么样？",
    "reply": "今天是晴天，温度25°C。"
  }
}
```

### 记录格式

记录以markdown格式存储，结构如下:

```markdown
## 2024-01-15 10:30:45
### 用户请求
今天天气怎么样？
### 模型回复
今天是晴天，温度25°C。
```

记录按日期组织，每天的对话存储在名为`{YYYY-MM-DD}.txt`的单独文件中。


## 依赖项

- **Spring Boot**: 3.5.8
- **Spring AI**: 1.1.0
- **Java**: 17+

**注意**: 这是一个基于Spring AI的MCP服务器实现。有关MCP的更多信息，请参阅[官方MCP文档](https://modelcontextprotocol.io/)。