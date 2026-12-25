CREATE TABLE
  master_car_models (
    vmodel_id VARCHAR(50) PRIMARY KEY NOT NULL,
    vbrand_id VARCHAR(50) NOT NULL,
    vmodel_code VARCHAR(30) NOT NULL UNIQUE,
    vmodel_name VARCHAR(100) NOT NULL,
    vbody_type VARCHAR(30) NULL,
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
      TIME ZONE NULL,
      CONSTRAINT fk_master_car_models_brand FOREIGN KEY (vbrand_id) REFERENCES master_car_brands (vbrand_id)
  );

CREATE UNIQUE INDEX uk_master_car_models_brand_name ON master_car_models (vbrand_id, vmodel_name);

CREATE INDEX idx_master_car_models_brand ON master_car_models (vbrand_id);