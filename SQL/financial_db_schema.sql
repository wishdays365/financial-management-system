-- ================================
-- 金融管理系统 - 数据库建表脚本
-- 数据库: financial_db
-- ================================

-- 1. 客户表
CREATE TABLE customer (
    customer_id     SERIAL PRIMARY KEY,
    customer_name   VARCHAR(50) NOT NULL,
    id_card         VARCHAR(18) NOT NULL UNIQUE,
    phone           VARCHAR(20) NOT NULL,
    email           VARCHAR(100),
    login_password  VARCHAR(100) NOT NULL,
    create_time     TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 2. 银行卡表
CREATE TABLE bank_card (
    card_id         VARCHAR(19) PRIMARY KEY,
    customer_id     INT NOT NULL REFERENCES customer(customer_id),
    card_type       VARCHAR(10) NOT NULL CHECK (card_type IN ('储蓄卡', '信用卡')),
    open_date       DATE DEFAULT CURRENT_DATE,
    balance         DECIMAL(15,2) DEFAULT 0.00
);

-- 3. 理财产品表
CREATE TABLE financial_product (
    product_id      SERIAL PRIMARY KEY,
    product_name    VARCHAR(100) NOT NULL,
    description     TEXT,
    min_amount      DECIMAL(15,2) NOT NULL,
    term_years      INT NOT NULL,
    annual_rate     DECIMAL(5,2) NOT NULL,
    status          VARCHAR(10) DEFAULT '在售' CHECK (status IN ('在售', '下架'))
);

-- 4. 保险表
CREATE TABLE insurance (
    insurance_id    SERIAL PRIMARY KEY,
    insurance_name  VARCHAR(100) NOT NULL,
    target_group    VARCHAR(100),
    coverage_items  TEXT,
    amount          DECIMAL(15,2) NOT NULL,
    term_years      INT NOT NULL,
    status          VARCHAR(10) DEFAULT '在售' CHECK (status IN ('在售', '下架'))
);

-- 5. 基金表
CREATE TABLE fund (
    fund_id         SERIAL PRIMARY KEY,
    fund_name       VARCHAR(100) NOT NULL,
    fund_type       VARCHAR(20),
    risk_level      VARCHAR(10) CHECK (risk_level IN ('低风险', '中风险', '高风险')),
    fund_manager    VARCHAR(50),
    status          VARCHAR(10) DEFAULT '在售' CHECK (status IN ('在售', '下架'))
);

-- 6. 资产表（客户购买记录）
CREATE TABLE asset (
    asset_id        SERIAL PRIMARY KEY,
    customer_id     INT NOT NULL REFERENCES customer(customer_id),
    product_type    VARCHAR(10) NOT NULL CHECK (product_type IN ('理财', '保险', '基金')),
    product_id      INT NOT NULL,
    quantity        INT NOT NULL DEFAULT 1,
    amount          DECIMAL(15,2) NOT NULL,
    income          DECIMAL(15,2) DEFAULT 0.00,
    status          VARCHAR(10) DEFAULT '可用' CHECK (status IN ('可用', '冻结')),
    purchase_time   TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 索引
CREATE INDEX idx_customer_phone ON customer(phone);
CREATE INDEX idx_customer_id_card ON customer(id_card);
CREATE INDEX idx_card_customer ON bank_card(customer_id);
CREATE INDEX idx_asset_customer ON asset(customer_id);
CREATE INDEX idx_asset_product ON asset(product_type, product_id);
