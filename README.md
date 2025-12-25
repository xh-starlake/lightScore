# LightScore

一个基于Spigot API的Minecraft分数存储插件，用于管理玩家的分数数据。该项目用于服务器记录玩家分数，配合其他可以调用增加分数的插件，可以进行活动积分。

## 功能特点

- 基于MySQL数据库存储分数数据
- 提供简单易用的命令行接口
- 支持分数增加和查询功能
- 兼容Minecraft 1.18.1版本

## 命令说明

### 1. 增加分数

```
/lightnumadd
别名: /ladd
权限: lightnum.add
描述: 增加玩家的分数
```

### 2. 查询分数

```
/lightnumseek
别名: /lseek
权限: lightnum.seek
描述: 查看玩家自己的分数
```

## 安装步骤

1. 确保您的服务器运行的是Spigot 1.18.1或兼容版本
2. 下载插件的JAR文件（LightScore-1.0-SNAPSHOT.jar）
3. 将JAR文件放入服务器的 `plugins`目录中
4. 启动服务器，插件会自动生成配置文件
5. 编辑配置文件 `plugins/LightScore/config.yml`，配置MySQL数据库连接信息
6. 重启服务器，插件将连接到数据库并开始工作

## 配置文件说明

```yaml
# MySQL数据库配置
mysql:
  # 数据库主机地址
  host: localhost
  
  # 认证信息
  auth-data:
    # 数据库用户名
    username: root
    # 数据库密码
    password: password
    # 数据库名称
    database: lightscore
    # 数据库端口
    port: 3306
```

## 数据库结构

插件会自动创建所需的数据库表，用于存储玩家的分数数据。

## 权限节点

- `lightnum.add`: 允许使用增加分数命令
- `lightnum.seek`: 允许使用查询分数命令

## 开发环境

- Java 8
- Maven 3.8.1+
- Spigot API 1.18.1-R0.1-SNAPSHOT
- MySQL Connector Java 8.0.27
