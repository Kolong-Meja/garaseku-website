CREATE TABLE
  master_customers (
    vcustomer_id VARCHAR(50) PRIMARY KEY NOT NULL,
    vcustomer_code VARCHAR(30) NOT NULL UNIQUE,
    vfullname VARCHAR(150) NOT NULL,
    vemail VARCHAR(100) NULL,
    vphonenumber VARCHAR(20) NOT NULL,
    vid_number VARCHAR(50) NULL,
    vaddress TEXT NULL,
    vcity VARCHAR(100) NULL,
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
      TIME ZONE NULL
  );

CREATE INDEX idx_master_customers_phone ON master_customers (vphonenumber);

CREATE INDEX idx_master_customers_email ON master_customers (vemail);