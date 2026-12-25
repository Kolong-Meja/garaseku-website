CREATE TABLE
  sales_order_items (
    vsales_order_item_id VARCHAR(50) PRIMARY KEY NOT NULL,
    vsales_order_id VARCHAR(50) NOT NULL,
    vunit_id VARCHAR(50) NOT NULL,
    vunit_price NUMERIC(19, 2) NOT NULL,
    vdiscount_amount NUMERIC(19, 2) NOT NULL DEFAULT 0,
    vsubtotal NUMERIC(19, 2) NOT NULL,
    created_by VARCHAR(100) NULL,
    created_at TIMESTAMP
    WITH
      TIME ZONE DEFAULT CURRENT_TIMESTAMP,
      updated_by VARCHAR(100) NULL,
      updated_at TIMESTAMP
    WITH
      TIME ZONE DEFAULT CURRENT_TIMESTAMP,
      deleted_by VARCHAR(100) NULL,
      deleted_at TIMESTAMP
    WITH
      TIME ZONE NULL,
      CONSTRAINT uk_sales_order_items_unit UNIQUE (vunit_id),
      CONSTRAINT fk_sales_order_items_order FOREIGN KEY (vsales_order_id) REFERENCES sales_orders (vsales_order_id) ON DELETE CASCADE,
      CONSTRAINT fk_sales_order_items_unit FOREIGN KEY (vunit_id) REFERENCES master_car_units (vunit_id),
      CONSTRAINT ck_sales_order_items_amounts CHECK (
        vunit_price >= 0
        AND vdiscount_amount >= 0
        AND vsubtotal >= 0
      )
  );

CREATE INDEX idx_sales_order_items_order ON sales_order_items (vsales_order_id);

CREATE TABLE
  sales_payments (
    vpayment_id VARCHAR(50) PRIMARY KEY NOT NULL,
    vsales_order_id VARCHAR(50) NOT NULL,
    vpayment_number VARCHAR(30) NOT NULL UNIQUE,
    vpayment_date DATE NOT NULL DEFAULT CURRENT_DATE,
    vpayment_method VARCHAR(30) NOT NULL,
    vamount NUMERIC(19, 2) NOT NULL,
    vreference_number VARCHAR(100) NULL,
    vstatus VARCHAR(30) NOT NULL DEFAULT 'PENDING',
    vnotes TEXT NULL,
    created_by VARCHAR(100) NULL,
    created_at TIMESTAMP
    WITH
      TIME ZONE DEFAULT CURRENT_TIMESTAMP,
      updated_by VARCHAR(100) NULL,
      updated_at TIMESTAMP
    WITH
      TIME ZONE DEFAULT CURRENT_TIMESTAMP,
      deleted_by VARCHAR(100) NULL,
      deleted_at TIMESTAMP
    WITH
      TIME ZONE NULL,
      CONSTRAINT fk_sales_payments_order FOREIGN KEY (vsales_order_id) REFERENCES sales_orders (vsales_order_id) ON DELETE CASCADE,
      CONSTRAINT ck_sales_payments_amount CHECK (vamount > 0),
      CONSTRAINT ck_sales_payments_status CHECK (
        vstatus IN ('PENDING', 'PAID', 'FAILED', 'REFUNDED')
      )
  );

CREATE INDEX idx_sales_payments_order ON sales_payments (vsales_order_id);

CREATE INDEX idx_sales_payments_date ON sales_payments (vpayment_date);