CREATE TABLE
  master_car_variants (
    vvariant_id VARCHAR(50) PRIMARY KEY NOT NULL,
    vmodel_id VARCHAR(50) NOT NULL,
    vengine_id VARCHAR(50) NULL,
    vvariant_code VARCHAR(30) NOT NULL UNIQUE,
    vvariant_name VARCHAR(100) NOT NULL,
    vyear SMALLINT NOT NULL,
    vbase_price NUMERIC(19, 2) NOT NULL,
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
      CONSTRAINT fk_master_car_variants_model FOREIGN KEY (vmodel_id) REFERENCES master_car_models (vmodel_id),
      CONSTRAINT fk_master_car_variants_engine FOREIGN KEY (vengine_id) REFERENCES master_engines (vengine_id),
      CONSTRAINT ck_master_car_variants_year CHECK (vyear BETWEEN 1886 AND 2200),
      CONSTRAINT ck_master_car_variants_price CHECK (vbase_price >= 0)
  );

CREATE INDEX idx_master_car_variants_model ON master_car_variants (vmodel_id);

CREATE INDEX idx_master_car_variants_engine ON master_car_variants (vengine_id);