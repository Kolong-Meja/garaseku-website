CREATE TABLE
  master_users (
    vuser_id VARCHAR(50) PRIMARY KEY NOT NULL,
    vusername VARCHAR(100) NOT NULL UNIQUE,
    vemail VARCHAR(100) NOT NULL UNIQUE,
    vphone_number VARCHAR(20) NULL,
    vpassword VARCHAR(100) NOT NULL,
    vfullname VARCHAR(150) NULL,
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

CREATE INDEX idx_master_users_phone_number ON master_users (vphone_number);

CREATE INDEX idx_master_users_email ON master_users (vemail);

CREATE INDEX idx_master_users_username ON master_users (vusername);
