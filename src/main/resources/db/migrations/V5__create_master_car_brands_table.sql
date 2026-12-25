CREATE TABLE
  master_car_brands (
    vbrand_id VARCHAR(50) PRIMARY KEY NOT NULL,
    vbrand_code VARCHAR(30) NOT NULL UNIQUE,
    vbrand_name VARCHAR(100) NOT NULL UNIQUE,
    vdescription TEXT NULL,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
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

CREATE INDEX idx_master_car_brands_active ON master_car_brands (is_active);