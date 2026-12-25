CREATE TABLE
  sales_orders (
    vsales_order_id VARCHAR(50) PRIMARY KEY NOT NULL,
    vsales_order_number VARCHAR(30) NOT NULL UNIQUE,
    vcustomer_id VARCHAR(50) NOT NULL,
    vsalesperson_id VARCHAR(50) NULL,
    vorder_date DATE NOT NULL DEFAULT CURRENT_DATE,
    vstatus VARCHAR(30) NOT NULL DEFAULT 'DRAFT',
    vsubtotal NUMERIC(19, 2) NOT NULL DEFAULT 0,
    vdiscount_amount NUMERIC(19, 2) NOT NULL DEFAULT 0,
    vtax_amount NUMERIC(19, 2) NOT NULL DEFAULT 0,
    vtotal_amount NUMERIC(19, 2) NOT NULL DEFAULT 0,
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
      CONSTRAINT fk_sales_orders_customer FOREIGN KEY (vcustomer_id) REFERENCES master_customers (vcustomer_id),
      CONSTRAINT fk_sales_orders_salesperson FOREIGN KEY (vsalesperson_id) REFERENCES master_users (vuserid) ON DELETE SET NULL,
      CONSTRAINT ck_sales_orders_status CHECK (
        vstatus IN (
          'DRAFT',
          'BOOKED',
          'CONFIRMED',
          'COMPLETED',
          'CANCELLED'
        )
      ),
      CONSTRAINT ck_sales_orders_amounts CHECK (
        vsubtotal >= 0
        AND vdiscount_amount >= 0
        AND vtax_amount >= 0
        AND vtotal_amount >= 0
      )
  );

CREATE INDEX idx_sales_orders_customer ON sales_orders (vcustomer_id);

CREATE INDEX idx_sales_orders_status ON sales_orders (vstatus);

CREATE INDEX idx_sales_orders_date ON sales_orders (vorder_date);