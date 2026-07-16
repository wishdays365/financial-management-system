-- ================================
-- 金融管理系统 - 测试数据
-- 注意：密码使用 BCrypt 加密（默认密码均为 123456）
-- ================================

-- 客户（BCrypt 密码对应明文：123456）
INSERT INTO customer (customer_name, id_card, phone, email, login_password) VALUES
('张三', '110101199001011234', '13800138001', 'zhangsan@email.com', '$2a$10$3WnUGEAb0Vx1n.iy9NDyeeO7cK1aBTBZJFmL41BMBB1yH9fmdcSZq'),
('李四', '110101199002021235', '13800138002', 'lisi@email.com', '$2a$10$3WnUGEAb0Vx1n.iy9NDyeeO7cK1aBTBZJFmL41BMBB1yH9fmdcSZq'),
('王五', '110101199003031236', '13800138003', 'wangwu@email.com', '$2a$10$3WnUGEAb0Vx1n.iy9NDyeeO7cK1aBTBZJFmL41BMBB1yH9fmdcSZq');

-- 银行卡
INSERT INTO bank_card (card_id, customer_id, card_type, balance) VALUES
('6222021234567890123', 1, '储蓄卡', 50000.00),
('6222021234567890124', 1, '信用卡', 10000.00),
('6222021234567890125', 2, '储蓄卡', 80000.00),
('6222021234567890126', 3, '储蓄卡', 30000.00);

-- 理财产品
INSERT INTO financial_product (product_name, description, min_amount, term_years, annual_rate) VALUES
('稳健宝1号', '低风险理财产品，适合保守型投资者', 1000.00, 1, 3.50),
('增值宝2号', '中等收益理财产品', 5000.00, 2, 4.20),
('卓越宝3号', '高收益理财产品', 10000.00, 3, 5.00),
('天天利', '灵活存取，按日计息', 100.00, 1, 2.80);

-- 保险
INSERT INTO insurance (insurance_name, target_group, coverage_items, amount, term_years) VALUES
('健康一生', '18-50岁', '重大疾病、住院医疗', 5000.00, 10),
('平安出行', '全年龄段', '意外伤害、交通事故', 2000.00, 5),
('养老无忧', '30-55岁', '养老保险、年金返还', 10000.00, 20),
('家庭财产险', '房屋所有者', '火灾、盗窃、水管爆裂', 3000.00, 3);

-- 基金
INSERT INTO fund (fund_name, fund_type, risk_level, fund_manager) VALUES
('华夏成长混合', '混合型', '中风险', '王经理'),
('易方达蓝筹精选', '股票型', '高风险', '张经理'),
('天弘余额宝货币', '货币型', '低风险', '李经理'),
('南方中证500ETF', '指数型', '中风险', '赵经理');

-- 资产（客户购买记录）
INSERT INTO asset (customer_id, product_type, product_id, quantity, amount, income, status) VALUES
(1, '理财', 1, 1, 5000.00, 87.50, '可用'),
(1, '基金', 3, 1000, 1000.00, 12.30, '可用'),
(2, '理财', 3, 1, 10000.00, 250.00, '可用'),
(2, '保险', 1, 1, 5000.00, 0.00, '可用'),
(3, '基金', 1, 500, 5000.00, -150.00, '冻结');
