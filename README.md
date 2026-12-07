![苍穹外卖 Banner](docs/images/banner.jpg)

# 苍穹外卖（sky-take-out）复刻版

黑马程序员《苍穹外卖》SpringBoot + SSM 企业级项目实战的完整服务端复刻实现。代码按视频课程的原版工程结构组织（`sky-common` / `sky-pojo` / `sky-server` 三模块），功能覆盖课程 Day01–Day11 的后端全部内容，并可直接编译、启动、调用接口。

## 界面预览

> 说明：本仓库目前交付的是**后端服务**，下列界面为配套的视觉设计方案（AI 生成的效果图），用于表达产品形态与后续前端开发目标，**不是真实运行截图**。后端接口已全部就绪，前端按此设计接入即可。

**移动端（微信小程序点餐）** —— 首页分类与菜品列表、商品详情口味选择、购物车与结算。

![移动端小程序界面](docs/images/ui-mobile.jpg)

**商家管理端（Web 后台）** —— 工作台数据看板、订单/菜品/套餐/员工管理与统计报表。

![管理员界面](docs/images/ui-admin.jpg)

**多门店 SaaS 平台** —— 门店经营总览、门店排名、多门店营业额对比与实时订单流。

![SaaS 平台界面](docs/images/ui-saas.jpg)

## 一、技术栈

| 分类 | 选型 |
| --- | --- |
| 基础框架 | Spring Boot 2.7.3、Spring MVC |
| 持久层 | MyBatis 2.2.0、PageHelper 1.4.6、Druid 连接池（Spring 默认 Hikari） |
| 数据库 | MySQL 8（生产）/ H2 2.1（本地演示，MySQL 兼容模式） |
| 缓存 | Redis 7 + Spring Data Redis + Spring Cache |
| 鉴权 | JWT（jjwt 0.11.5）+ ThreadLocal 上下文 |
| 接口文档 | Knife4j 3.0.2（Swagger2） |
| 其他 | Lombok、AOP 自定义注解、WebSocket、Apache POI |

## 二、模块结构

```
sky-take-out
├── sky-common            公共模块
│   ├── constant          常量（JWT、消息、状态、Redis key…）
│   ├── context           BaseContext（ThreadLocal 保存当前登录 id）
│   ├── enumeration       OperationType（INSERT/UPDATE）
│   ├── exception         自定义业务异常体系
│   ├── json              JacksonObjectMapper（日期格式化 / Long 转 String）
│   ├── properties        JwtProperties、WeChatProperties
│   ├── result            Result、PageResult
│   └── utils             JwtUtil、HttpClientUtil
├── sky-pojo              实体模块
│   ├── entity            Employee、Category、Dish、DishFlavor、Setmeal…
│   ├── dto               各接口入参
│   └── vo                各接口出参、报表 VO
├── sky-server            业务模块
│   ├── annotation        @AutoFill
│   ├── aspect            AutoFillAspect（公共字段自动填充）
│   ├── config            WebMvc / Redis / Cache / WebSocket 配置
│   ├── controller        admin（管理端）、user（小程序端）
│   ├── handler           GlobalExceptionHandler
│   ├── interceptor       管理端 / 用户端 JWT 拦截器
│   ├── mapper            12 个 Mapper 接口 + resources/mapper 下的 XML
│   ├── service           业务接口与实现
│   ├── task              （预留定时任务）
│   ├── utils             FileStorageUtil（本地文件上传）
│   └── websocket         WebSocketServer（来单提醒）
└── db
    └── sky.sql           MySQL 完整建库建表 + 初始化数据脚本
```

## 三、如何运行

### 方式 A：零依赖启动（默认，dev 配置）

只需要 JDK 11 和本地 Redis，数据库用内存版 H2，启动后自动建表并写入初始化数据。

```bash
# 1. 启动 Redis（默认 6379，无密码）
redis-server

# 2. 编译打包
mvn -DskipTests package

# 3. 启动
java -jar sky-server/target/sky-server-1.0-SNAPSHOT.jar
```

服务端口 `8080`，接口文档 <http://localhost:8080/doc.html>。

### 方式 B：MySQL + Redis（与课程一致，prod 配置）

```bash
# 1. 导入数据库脚本
mysql -uroot -p < db/sky.sql

# 2. 启动 Redis
redis-server

# 3. 以 prod 配置启动（数据库账号密码可用 -D 覆盖）
java -jar sky-server/target/sky-server-1.0-SNAPSHOT.jar \
  --spring.profiles.active=prod \
  --sky.mysql.host=localhost \
  --sky.mysql.password=你的密码
```

> prod 配置下 `spring.sql.init.mode=never`，不会覆盖你已有的数据库；表结构与初始数据以 `db/sky.sql` 为准。

## 四、默认账号

| 端 | 登录方式 |
| --- | --- |
| 管理端 | 用户名 `admin`，密码 `123456`（新增员工默认密码也是 123456） |
| 小程序端 | `POST /user/user/login`，`code` 传 `dev-test-user` 可直接登录测试用户（无需真实微信 appid） |

登录后：管理端把返回的 token 放在请求头 `token`，用户端放在请求头 `authentication`。

## 五、已实现功能

**管理端（/admin/\*\*）**

- 员工管理：登录、退出、新增、分页、启用禁用、按 id 查、编辑、修改密码
- 分类管理：新增、分页、删除（含关联校验）、修改、启用禁用、按类型查询
- 菜品管理：新增（含口味）、分页、批量删除（起售/被套餐关联校验）、回显、修改、起售停售、按分类查询
- 套餐管理：新增（含套餐菜品关系）、分页、批量删除、回显、修改、起售停售（含停售菜品校验）、按分类查询
- 店铺管理：设置 / 查询营业状态（Redis）
- 订单管理：条件搜索、各状态数量统计、订单详情、接单、拒单、取消、派送、完成
- 统计报表：营业额、用户、订单、销量 Top10
- 工作台：今日运营数据、订单总览、菜品总览、套餐总览
- 通用：文件上传

**用户端（/user/\*\*）**

- 微信登录（本地可用 dev code 模拟）
- 店铺状态查询
- 分类、菜品、套餐浏览（菜品走 Redis 缓存，套餐走 Spring Cache）
- 套餐菜品明细
- 地址簿：列表、新增、详情、修改、设默认
- 购物车：添加、列表、减一、清空
- 订单：提交、支付（模拟）、历史订单、详情、取消、再来一单

**横切能力**

- JWT 双端拦截器 + ThreadLocal 用户上下文
- 公共字段（create_time / update_time / create_user / update_user）AOP 自动填充
- 全局异常处理（业务异常、唯一键冲突、SQL 异常）
- 统一返回结果与分页封装、Long 转 String 解决前端精度丢失
- WebSocket 来单提醒

## 六、与课程原版的差异（为可离线运行做的等效替换）

| 原版 | 本项目 | 说明 |
| --- | --- | --- |
| 阿里云 OSS 上传 | `FileStorageUtil` 存本地 `./upload`，通过 `/images/**` 访问 | 免去 OSS AK/SK，接口签名与返回格式不变 |
| 微信小程序登录 | 保留真实 `jscode2session` 调用，另支持 `dev-` 前缀 code 直通 | 无 appid 也能联调 |
| 微信支付 | `payment` 接口模拟支付成功并推送 WebSocket 消息 | 真实支付需商户号与证书 |
| MySQL | dev 用 H2（MySQL 模式），prod 用 MySQL | 一套代码两种运行方式 |
| 导出运营数据 Excel | 未实现 | POI 依赖已引入，可按需补 |

## 七、接口速查（部分）

```text
POST   /admin/employee/login            员工登录
GET    /admin/employee/page?page=&pageSize=&name=
POST   /admin/employee                  新增员工
POST   /admin/employee/status/{status}?id=
GET    /admin/dish/page?page=&pageSize=&categoryId=&status=
POST   /admin/dish                      新增菜品
POST   /user/user/login                 {"code":"dev-test-user"}
GET    /user/dish/list?categoryId=
POST   /user/shoppingCart/add           {"dishId":51,"dishFlavor":"微辣"}
POST   /user/order/submit               用户下单
PUT    /user/order/payment              订单支付
GET    /admin/order/conditionSearch?page=&pageSize=&status=
GET    /admin/report/turnoverStatistics?begin=&end=
```

完整的请求/响应结构与参数说明见运行后打开的 Knife4j 文档。

## 八、验证记录

本地已完成以下主流程联调（HTTP 200 且业务 code=1）：员工登录/新增/禁用/重名报错、分类增删改查与关联删除拦截、菜品增改查/起售删除拦截/停售删除、套餐启售、用户登录、菜品与套餐查询（命中 Redis 缓存）、加购物车、下单、支付、接单、派送、完成、订单统计、四类报表、工作台数据、文件上传、未带 token 返回 401。
