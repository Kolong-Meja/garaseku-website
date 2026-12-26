CREATE TABLE
  master_roles (
    vrole_id VARCHAR(50) PRIMARY KEY NOT NULL,
    vrole_name VARCHAR(100) NOT NULL UNIQUE,
    vrole_desc TEXT NULL,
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