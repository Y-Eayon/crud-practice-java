# 笔记管理系统（带登录）

基于springboot+mybatis的笔记后端项目



## 项目介绍

Spring Boot + MyBatis 笔记后端服务｜9 个 RESTful 接口 · Session 鉴权与拦截器 · 手写分页 · 索引优化


## 技术栈

后端：Springboot，MyBatis，Lombok，SLF4J日志

数据库：MySql

接口测试：Postman



## 表结构

1,note表

| **字段名**  | **数据类型** | **允许空** |   **键约束**   | **默认值** |  **说明**  |
| :---------: | :----------: | :--------: | :------------: | :--------: | :--------: |
|     id      |    bigint    |     N      | AUTO_INCREMENT |            |   笔记id   |
|    name     | varchar(100) |     Y      |                |            |  笔记名称  |
| create_time |   datetime   |     Y      |                |            |  创建时间  |
| change_time |   datetime   |     Y      |                |            |  修改时间  |
|   content   |     text     |     Y      |                |            |  笔记内容  |
|   user_id   |    bigint    |     N      |                |            | 所属用户id |

2，user表

| **字段名**  | **数据类型** | **允许空** |   **键约束**   | **默认值** |      **说明**      |
| :---------: | :----------: | :--------: | :------------: | :--------: | :----------------: |
|     id      |    bigint    |     N      | AUTO_INCREMENT |            |       用户id       |
|  nickname   |  varchar(6)  |     N      |                |            |      用户昵称      |
|     sex     |  varchar(1)  |     N      |                |            |      用户性别      |
|  birthday   |     date     |     Y      |                |            |      用户生日      |
|  username   | varchar(20)  |     N      |     UNIQUE     |            |       用户名       |
|  password   | varchar(60)  |     N      |                |            | 用户密码（非明文） |
| create_time |   datetime   |     N      |                |            |      创建时间      |
| change_time |   datetime   |     N      |                |            |      修改时间      |

## 接口列表

1，user接口表

|  **接口地址**  | **请求方式** |   **接口说明**   |     **请求参数**     |    **返回说明**     |
| :------------: | :----------: | :--------------: | :------------------: | :-----------------: |
| /user/register |     POST     |     用户注册     | JSON请求体（示例一） | 成功返回status：200 |
|  /user/login   |     POST     |     用户登录     | JSON请求体（示例二） | 成功返回status：200 |
|  /user/logout  |     POST     |     用户登出     |          无          | 成功返回status：200 |
|    /user/me    |     GET      | 用户登录状态校验 |          无          | 成功返回status：200 |

示例一（用户注册JSON）：

```json
{

  "nickname":"昵称测试3",

  "sex":"男",

  "birthday":"2003-09-10",

  "username":"c512867667",

  "password":"xiao1206"

}
```

示例二（用户登录JSON）：

```JSON
{

  "username":"c512867667",

  "password":"xiao1206"

}
```

2，note接口表

|  **接口地址**  | **请求方式** |  **接口说明**  |           **请求参数**            |    **返回说明**     |      |
| :------------: | :----------: | :------------: | :-------------------------------: | :-----------------: | ---- |
|     /note      |     POST     |    增加笔记    |       JSON请求体（示例一）        | 成功返回status：200 |      |
| /note/{noteId} |    DELETE    |    删除笔记    | 路径参数@PathVariable Long noteId | 成功返回status：200 |      |
|     /note      |     PUT      |    修改笔记    |       JSON请求体（示例二）        | 成功返回status：200 |      |
| /note/{noteId} |     GET      | 根据ID查询笔记 | 路径参数@PathVariable Long noteId | 成功返回status：200 |      |
|   /note/page   |     GET      |  分页查询笔记  |     ？pageNum={}&pageSize={}      | 成功返回status：200 |      |

示例一（增加笔记JSON）：

```JSON
{

  "name":"服务层路径优化测试2",

  "content":"测试内容"

}
```

示例二（修改笔记JSON）：

```JSON
{

  "id":12,

  "name":"服务层路径优化测试1",

  "content":"测试内容1"

}
```

## 启动方式

### 克隆仓库

git bash或IDEA内置终端执行命令

```bash
git clone https://github.com/Y-Eayon/crud-practice-java.git
```



### 数据库初始化

使用sql文件夹目录里面的sql按次序依次执行即可，后续会更新整合为一体的sql，注意初始化后的数据库没有初始数据需自行添加。



### 配置文件

在application.propertices文件中

将

```
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}
```

中的

username的值改为你自己的数据库账号

password的值改成你自己的数据库密码（如果你创建了系统变量DB_PASSWORD,设置其值为你的数据库密码，则无需修改）



### 依赖

双击点开pom.xml文件，检查依赖有没有缺失，如若缺失请使用maven下载，下载失败请配置maven有效下载源



### 启动

运行启动类JavaNotepadApplication即可。