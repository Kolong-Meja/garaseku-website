CREATE TABLE
  master_engines (
    vengine_id VARCHAR(50) PRIMARY KEY NOT NULL,
    vengine_code VARCHAR(30) NOT NULL UNIQUE,
    vengine_name VARCHAR(100) NOT NULL,
    vfuel_type VARCHAR(30) NOT NULL,
    vengine_capacity_cc INTEGER NULL,
    vcylinder_count SMALLINT NULL,
    vtransmission_type VARCHAR(30) NULL,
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
      CONSTRAINT ck_master_engines_capacity CHECK (
        vengine_capacity_cc IS NULL
        OR vengine_capacity_cc > 0
      ),
      CONSTRAINT ck_master_engines_cylinders CHECK (
        vcylinder_count IS NULL
        OR vcylinder_count > 0
      )
  );