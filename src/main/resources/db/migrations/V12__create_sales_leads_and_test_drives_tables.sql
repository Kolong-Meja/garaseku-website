CREATE TABLE
  sales_leads (
    vlead_id VARCHAR(50) PRIMARY KEY NOT NULL,
    vcustomer_id VARCHAR(50) NOT NULL,
    vassigned_to VARCHAR(50) NULL,
    vsource VARCHAR(30) NULL,
    vstatus VARCHAR(30) NOT NULL DEFAULT 'NEW',
    vinterested_variant_id VARCHAR(50) NULL,
    vnotes TEXT NULL,
    vnext_follow_up_at TIMESTAMP
    WITH
      TIME ZONE NULL,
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
      CONSTRAINT fk_sales_leads_customer FOREIGN KEY (vcustomer_id) REFERENCES master_customers (vcustomer_id),
      CONSTRAINT fk_sales_leads_assigned_user FOREIGN KEY (vassigned_to) REFERENCES master_users (vuserid) ON DELETE SET NULL,
      CONSTRAINT fk_sales_leads_variant FOREIGN KEY (vinterested_variant_id) REFERENCES master_car_variants (vvariant_id) ON DELETE SET NULL,
      CONSTRAINT ck_sales_leads_status CHECK (
        vstatus IN ('NEW', 'CONTACTED', 'QUALIFIED', 'WON', 'LOST')
      )
  );

CREATE INDEX idx_sales_leads_customer ON sales_leads (vcustomer_id);

CREATE INDEX idx_sales_leads_assigned_user ON sales_leads (vassigned_to);

CREATE INDEX idx_sales_leads_status ON sales_leads (vstatus);

CREATE TABLE
  sales_test_drives (
    vtestdrive_id VARCHAR(50) PRIMARY KEY NOT NULL,
    vlead_id VARCHAR(50) NULL,
    vcustomer_id VARCHAR(50) NOT NULL,
    vunit_id VARCHAR(50) NOT NULL,
    vassigned_to VARCHAR(50) NULL,
    vscheduled_at TIMESTAMP
    WITH
      TIME ZONE NOT NULL,
      vcompleted_at TIMESTAMP
    WITH
      TIME ZONE NULL,
      vstatus VARCHAR(30) NOT NULL DEFAULT 'SCHEDULED',
      vfeedback TEXT NULL,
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
      CONSTRAINT fk_sales_test_drives_lead FOREIGN KEY (vlead_id) REFERENCES sales_leads (vlead_id) ON DELETE SET NULL,
      CONSTRAINT fk_sales_test_drives_customer FOREIGN KEY (vcustomer_id) REFERENCES master_customers (vcustomer_id),
      CONSTRAINT fk_sales_test_drives_unit FOREIGN KEY (vunit_id) REFERENCES master_car_units (vunit_id),
      CONSTRAINT fk_sales_test_drives_user FOREIGN KEY (vassigned_to) REFERENCES master_users (vuserid) ON DELETE SET NULL,
      CONSTRAINT ck_sales_test_drives_status CHECK (
        vstatus IN ('SCHEDULED', 'COMPLETED', 'CANCELLED', 'NO_SHOW')
      )
  );

CREATE INDEX idx_sales_test_drives_schedule ON sales_test_drives (vscheduled_at);

CREATE INDEX idx_sales_test_drives_customer ON sales_test_drives (vcustomer_id);