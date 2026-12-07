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
