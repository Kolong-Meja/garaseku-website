CREATE TABLE
  master_user_settings (
    vusersetting_id VARCHAR(50) PRIMARY KEY NOT NULL,
    vuser_id VARCHAR(50) NOT NULL,
    vsetting_key VARCHAR(100) NOT NULL,
    vsetting_value VARCHAR(1000) NOT NULL,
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
      CONSTRAINT uk_master_user_settings_user_key UNIQUE (vuser_id, vsetting_key),
      CONSTRAINT fk_master_user_settings_user FOREIGN KEY (vuser_id) REFERENCES master_users (vuser_id) ON DELETE CASCADE
  );

CREATE INDEX idx_master_user_settings_user ON master_user_settings (vuser_id);

CREATE INDEX idx_master_user_settings_key ON master_user_settings (vsetting_key);
