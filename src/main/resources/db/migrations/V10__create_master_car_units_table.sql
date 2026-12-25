CREATE TABLE
  master_car_units (
    vunit_id VARCHAR(50) PRIMARY KEY NOT NULL,
    vvariant_id VARCHAR(50) NOT NULL,
    vcolor_id VARCHAR(50) NULL,
    vstock_number VARCHAR(50) NOT NULL UNIQUE,
    vvin_number VARCHAR(50) NULL UNIQUE,
    venginenumber VARCHAR(50) NULL UNIQUE,
    vproduction_year SMALLINT NOT NULL,
    vkilometer INTEGER NOT NULL DEFAULT 0,
    vpurchase_price NUMERIC(19, 2) NULL,
    vselling_price NUMERIC(19, 2) NULL,
    vstatus VARCHAR(30) NOT NULL DEFAULT 'AVAILABLE',
    vacquired_at DATE NULL,
    vsold_at DATE NULL,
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
      CONSTRAINT fk_master_car_units_variant FOREIGN KEY (vvariant_id) REFERENCES master_car_variants (vvariant_id),
      CONSTRAINT fk_master_car_units_color FOREIGN KEY (vcolor_id) REFERENCES master_car_colors (vcolor_id),
      CONSTRAINT ck_master_car_units_status CHECK (
        vstatus IN (
          'AVAILABLE',
          'BOOKED',
          'SOLD',
          'SERVICE',
          'CANCELLED'
        )
      ),
      CONSTRAINT ck_master_car_units_year CHECK (vproduction_year BETWEEN 1886 AND 2200),
      CONSTRAINT ck_master_car_units_kilometer CHECK (vkilometer >= 0),
      CONSTRAINT ck_master_car_units_prices CHECK (
        (
          vpurchase_price IS NULL
          OR vpurchase_price >= 0
        )
        AND (
          vselling_price IS NULL
          OR vselling_price >= 0
        )
      )
  );

CREATE INDEX idx_master_car_units_variant ON master_car_units (vvariant_id);

CREATE INDEX idx_master_car_units_status ON master_car_units (vstatus);