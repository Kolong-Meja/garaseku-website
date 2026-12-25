CREATE TABLE master_car_colors (
  vcolor_id VARCHAR(50) PRIMARY KEY NOT NULL,
  vcolor_code VARCHAR(30) NOT NULL UNIQUE,
  vcolor_name VARCHAR(50) NOT NULL UNIQUE,
  vhex_code VARCHAR(7) NULL,
  is_active BOOLEAN NOT NULL DEFAULT TRUE,
  created_by VARCHAR(100) NULL,
  created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
  updated_by VARCHAR(100) NULL,
  updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
  deleted_by VARCHAR(100) NULL,
  deleted_at TIMESTAMP WITH TIME ZONE NULL,
  CONSTRAINT ck_master_car_colors_hex CHECK (vhex_code IS NULL OR vhex_code ~ '^#[0-9A-Fa-f]{6}$')
);
