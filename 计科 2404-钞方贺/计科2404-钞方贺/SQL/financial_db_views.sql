-- 客户资产视图：查看客户名下所有资产及产品信息
CREATE OR REPLACE VIEW v_customer_assets AS
SELECT
    c.customer_id,
    c.customer_name,
    c.phone,
    a.asset_id,
    a.product_type,
    CASE
        WHEN a.product_type = '理财' THEN (SELECT product_name FROM financial_product WHERE product_id = a.product_id)
        WHEN a.product_type = '保险' THEN (SELECT insurance_name FROM insurance WHERE insurance_id = a.product_id)
        WHEN a.product_type = '基金' THEN (SELECT fund_name FROM fund WHERE fund_id = a.product_id)
    END AS product_name,
    a.quantity,
    a.amount,
    a.income,
    a.status,
    a.purchase_time
FROM customer c
JOIN asset a ON c.customer_id = a.customer_id;

-- 在售产品视图：查看所有在售产品
CREATE OR REPLACE VIEW v_available_products AS
SELECT '理财' AS product_type, product_id AS id, product_name AS name, description, min_amount AS price, annual_rate AS rate, term_years AS term, status
FROM financial_product WHERE status = '在售'
UNION ALL
SELECT '保险', insurance_id, insurance_name, coverage_items, amount, NULL, term_years, status
FROM insurance WHERE status = '在售'
UNION ALL
SELECT '基金', fund_id, fund_name, fund_type, NULL, NULL, NULL, status
FROM fund WHERE status = '在售';
