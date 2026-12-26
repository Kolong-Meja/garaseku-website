CREATE TABLE
  master_user_roles (
    vuser_id VARCHAR(50) NOT NULL,
    vrole_id VARCHAR(50) NOT NULL,
    PRIMARY KEY (vuser_id, vrole_id),
    CONSTRAINT fk_master_user_roles_user FOREIGN KEY (vuser_id) REFERENCES master_users (vuser_id) ON DELETE CASCADE,
    CONSTRAINT fk_master_user_roles_role FOREIGN KEY (vrole_id) REFERENCES master_roles (vrole_id) ON DELETE CASCADE
  );

CREATE INDEX idx_master_user_roles_role ON master_user_roles (vrole_id);
