-- 苍穹外卖 完整数据库脚本（MySQL 8）
drop database if exists sky_take_out;
create database if not exists sky_take_out default character set utf8mb4 collate utf8mb4_general_ci;
use sky_take_out;

-- 苍穹外卖 数据库表结构（MySQL / H2 通用）

create table employee
(
    id          bigint       not null auto_increment comment '主键',
    name        varchar(32)  not null comment '姓名',
    username    varchar(32)  not null comment '用户名',
    password    varchar(64)  not null comment '密码',
    phone       varchar(11)  not null comment '手机号',
    sex         varchar(2)   not null comment '性别',
    id_number   varchar(18)  not null comment '身份证号',
    status      int          not null default 1 comment '状态 0:禁用，1:启用',
    create_time datetime     null comment '创建时间',
    update_time datetime     null comment '更新时间',
    create_user bigint       null comment '创建人',
    update_user bigint       null comment '修改人',
    primary key (id),
    constraint idx_username unique (username)
) comment '员工信息';

create table category
(
    id          bigint      not null auto_increment comment '主键',
    type        int         null comment '类型   1 菜品分类 2 套餐分类',
    name        varchar(32) not null comment '分类名称',
    sort        int         not null default 0 comment '顺序',
    status      int         null default 0 comment '分类状态 0:禁用，1:启用',
    create_time datetime    null comment '创建时间',
    update_time datetime    null comment '更新时间',
    create_user bigint      null comment '创建人',
    update_user bigint      null comment '修改人',
    primary key (id),
    constraint idx_category_name unique (name)
) comment '菜品及套餐分类';

create table dish
(
    id          bigint         not null auto_increment comment '主键',
    name        varchar(32)    not null comment '菜品名称',
    category_id bigint         not null comment '菜品分类id',
    price       decimal(10, 2) null comment '菜品价格',
    image       varchar(255)   null comment '图片',
    description varchar(255)   null comment '描述信息',
    status      int            null default 1 comment '0 停售 1 起售',
    create_time datetime       null comment '创建时间',
    update_time datetime       null comment '更新时间',
    create_user bigint         null comment '创建人',
    update_user bigint         null comment '修改人',
    primary key (id),
    constraint idx_dish_name unique (name)
) comment '菜品';

create table dish_flavor
(
    id          bigint       not null auto_increment comment '主键',
    dish_id     bigint       not null comment '菜品',
    name        varchar(32)  null comment '口味名称',
    value       varchar(255) null comment '口味数据list',
    create_time datetime     null comment '创建时间',
    update_time datetime     null comment '更新时间',
    create_user bigint       null comment '创建人',
    update_user bigint       null comment '修改人',
    primary key (id)
) comment '菜品口味关系表';

create table setmeal
(
    id          bigint         not null auto_increment comment '主键',
    category_id bigint         not null comment '菜品分类id',
    name        varchar(32)    not null comment '套餐名称',
    price       decimal(10, 2) not null comment '套餐价格',
    status      int            null default 1 comment '状态 0:停用 1:启用',
    description varchar(255)   null comment '描述信息',
    image       varchar(255)   null comment '图片',
    create_time datetime       null comment '创建时间',
    update_time datetime       null comment '更新时间',
    create_user bigint         null comment '创建人',
    update_user bigint         null comment '修改人',
    primary key (id),
    constraint idx_setmeal_name unique (name)
) comment '套餐';

create table setmeal_dish
(
    id         bigint         not null auto_increment comment '主键',
    setmeal_id bigint         null comment '套餐id',
    dish_id    bigint         null comment '菜品id',
    name       varchar(32)    null comment '菜品名称 （冗余字段）',
    price      decimal(10, 2) null comment '菜品原价',
    copies     int            null comment '份数',
    primary key (id)
) comment '套餐菜品关系';

create table user
(
    id          bigint       not null auto_increment comment '主键',
    openid      varchar(45)  null comment '微信用户唯一标识',
    name        varchar(32)  null comment '姓名',
    phone       varchar(11)  null comment '手机号',
    sex         varchar(2)   null comment '性别',
    id_number   varchar(18)  null comment '身份证号',
    avatar      varchar(500) null comment '头像',
    create_time datetime     null comment '注册时间',
    primary key (id)
) comment '用户信息';

create table address_book
(
    id            bigint       not null auto_increment comment '主键',
    user_id       bigint       not null comment '用户id',
    consignee     varchar(50)  null comment '收货人',
    sex           varchar(2)   null comment '性别',
    phone         varchar(11)  not null comment '手机号',
    province_code varchar(12)  null comment '省级区划编号',
    province_name varchar(32)  null comment '省级名称',
    city_code     varchar(12)  null comment '市级区划编号',
    city_name     varchar(32)  null comment '市级名称',
    district_code varchar(12)  null comment '区级区划编号',
    district_name varchar(32)  null comment '区级名称',
    detail        varchar(200) null comment '详细地址',
    label         varchar(100) null comment '标签',
    is_default    int          not null default 0 comment '默认地址 1是',
    primary key (id)
) comment '地址簿';

create table shopping_cart
(
    id          bigint         not null auto_increment comment '主键',
    name        varchar(32)    null comment '商品名称',
    image       varchar(255)   null comment '图片',
    user_id     bigint         not null comment '主键',
    dish_id     bigint         null comment '菜品id',
    setmeal_id  bigint         null comment '套餐id',
    dish_flavor varchar(50)    null comment '口味',
    number      int            not null default 1 comment '数量',
    amount      decimal(10, 2) not null comment '金额',
    create_time datetime       null comment '创建时间',
    primary key (id)
) comment '购物车';

create table orders
(
    id                      bigint         not null auto_increment comment '主键',
    number                  varchar(50)    null comment '订单号',
    status                  int            not null default 1 comment '订单状态 1待付款 2待接单 3已接单 4派送中 5已完成 6已取消',
    user_id                 bigint         not null comment '下单用户',
    address_book_id         bigint         not null comment '地址id',
    order_time              datetime       not null comment '下单时间',
    checkout_time           datetime       null comment '结账时间',
    pay_method              int            not null default 1 comment '支付方式 1微信,2支付宝',
    pay_status              int            not null default 0 comment '支付状态 0未支付 1已支付 2退款',
    amount                  decimal(10, 2) not null comment '实收金额',
    remark                  varchar(100)   null comment '备注',
    phone                   varchar(11)    null comment '手机号',
    address                 varchar(255)   null comment '地址',
    user_name               varchar(32)    null comment '用户名称',
    consignee               varchar(32)    null comment '收货人',
    cancel_reason           varchar(255)   null comment '订单取消原因',
    rejection_reason        varchar(255)   null comment '订单拒绝原因',
    cancel_time             datetime       null comment '订单取消时间',
    estimated_delivery_time datetime       null comment '预计送达时间',
    delivery_status         int            not null default 1 comment '配送状态  1立即送出  0选择具体时间',
    tableware_number        int            null comment '餐具数量',
    tableware_status        int            null default 1 comment '餐具数量状态  1按餐量提供  0选择具体数量',
    pack_amount             int            null comment '打包费',
    primary key (id)
) comment '订单';

create table order_detail
(
    id          bigint         not null auto_increment comment '主键',
    name        varchar(32)    null comment '名字',
    image       varchar(255)   null comment '图片',
    order_id    bigint         not null comment '订单id',
    dish_id     bigint         null comment '菜品id',
    setmeal_id  bigint         null comment '套餐id',
    dish_flavor varchar(50)    null comment '口味',
    number      int            not null default 1 comment '数量',
    amount      decimal(10, 2) not null comment '金额',
    primary key (id)
) comment '订单明细';

-- 初始化数据
-- 员工：默认密码 123456（MD5）
insert into employee (id, name, username, password, phone, sex, id_number, status, create_time, update_time, create_user, update_user)
values (1, '管理员', 'admin', 'e10adc3949ba59abbe56e057f20f883e', '13812312312', '1', '110101199001010047', 1, now(), now(), 1, 1);

-- 分类：1 菜品分类 2 套餐分类
insert into category (id, type, name, sort, status, create_time, update_time, create_user, update_user) values
(11, 1, '酒水饮料', 10, 1, now(), now(), 1, 1),
(12, 1, '传统主食', 9, 1, now(), now(), 1, 1),
(13, 1, '川湘菜', 8, 1, now(), now(), 1, 1),
(14, 1, '其它菜系', 7, 1, now(), now(), 1, 1),
(15, 1, '江湖风味', 6, 1, now(), now(), 1, 1),
(16, 2, '商务套餐', 5, 1, now(), now(), 1, 1),
(17, 2, '人气套餐', 4, 1, now(), now(), 1, 1);

-- 菜品
insert into dish (id, name, category_id, price, image, description, status, create_time, update_time, create_user, update_user) values
(51, '膳当家黄焖鸡', 15, 35.00, '/images/dish-1.jpg', '精选鸡腿肉，配以青椒、香菇焖制而成', 1, now(), now(), 1, 1),
(52, '港式烧腊饭', 15, 38.00, '/images/dish-2.jpg', '蜜汁叉烧与烧鸭拼盘，佐以油亮米饭', 1, now(), now(), 1, 1),
(53, '娘娘的黄瓜', 15, 18.00, '/images/dish-3.jpg', '爽口开胃的凉拌黄瓜', 1, now(), now(), 1, 1),
(54, '王婆爱心藕片', 13, 22.00, '/images/dish-4.jpg', '香辣藕片，脆爽有嚼劲', 1, now(), now(), 1, 1),
(55, '水煮牛肉', 13, 45.00, '/images/dish-5.jpg', '麻辣鲜香，牛肉嫩滑', 1, now(), now(), 1, 1),
(56, '宫保鸡丁', 14, 32.00, '/images/dish-6.jpg', '经典川味，酸甜微辣', 1, now(), now(), 1, 1),
(57, '米饭', 12, 3.00, '/images/dish-7.jpg', '东北大米，粒粒饱满', 1, now(), now(), 1, 1),
(58, '可乐', 11, 5.00, '/images/dish-8.jpg', '冰镇可口可乐', 1, now(), now(), 1, 1),
(59, '鲜榨橙汁', 11, 12.00, '/images/dish-9.jpg', '现榨橙汁，无添加', 1, now(), now(), 1, 1);

-- 菜品口味
insert into dish_flavor (dish_id, name, value, create_time, update_time, create_user, update_user) values
(51, '辣度', '["不辣","微辣","中辣","重辣"]', now(), now(), 1, 1),
(51, '忌口', '["不要葱","不要蒜","不要香菜","不要辣椒"]', now(), now(), 1, 1),
(52, '辣度', '["不辣","微辣","中辣"]', now(), now(), 1, 1),
(55, '辣度', '["微辣","中辣","重辣"]', now(), now(), 1, 1),
(56, '忌口', '["不要花生","不要葱","不要蒜"]', now(), now(), 1, 1),
(58, '温度', '["常温","加冰"]', now(), now(), 1, 1);

-- 套餐
insert into setmeal (id, category_id, name, price, status, description, image, create_time, update_time, create_user, update_user) values
(61, 17, '人气双人餐', 68.00, 1, '黄焖鸡 + 烧腊饭 + 可乐 x2', '/images/setmeal-1.jpg', now(), now(), 1, 1),
(62, 16, '商务单人餐', 42.00, 1, '水煮牛肉 + 米饭 + 橙汁', '/images/setmeal-2.jpg', now(), now(), 1, 1);

-- 套餐菜品关系
insert into setmeal_dish (setmeal_id, dish_id, name, price, copies) values
(61, 51, '膳当家黄焖鸡', 35.00, 1),
(61, 52, '港式烧腊饭', 38.00, 1),
(61, 58, '可乐', 5.00, 2),
(62, 55, '水煮牛肉', 45.00, 1),
(62, 57, '米饭', 3.00, 1),
(62, 59, '鲜榨橙汁', 12.00, 1);

-- 测试用户（openid 与本地调试 code=dev-test-user 对应）
insert into user (id, openid, name, phone, sex, id_number, avatar, create_time)
values (1, 'dev-test-user', '测试用户', '13800000000', '1', '110101199001010047', '/images/avatar.jpg', now());

-- 测试用户默认地址
insert into address_book (id, user_id, consignee, sex, phone, province_code, province_name, city_code, city_name,
                          district_code, district_name, detail, label, is_default)
values (1, 1, '张三', '1', '13800000000', '350000', '福建省', '350600', '漳州市', '350602', '芗城区', '胜利西路 1 号', '公司', 1);
