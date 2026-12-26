package com.faisalrmdhn.GaraseKu.model.dto;

import com.faisalrmdhn.GaraseKu.model.entity.MasterCarBrand;

public record CarBrandDTO(String id, String code, String name, String description, boolean active) {
  public CarBrandDTO(String id, String code, String name, String description, boolean active) {
    this.id = id;
    this.code = code;
    this.name = name;
    this.description = description;
    this.active = active;
  }

  public static final CarBrandDTO fromObject(MasterCarBrand masterCarBrand) {
    return new CarBrandDTO(masterCarBrand.getVbrandId(), masterCarBrand.getVbrandCode(),
        masterCarBrand.getVbrandName(), masterCarBrand.getVdescription(), masterCarBrand.isActive());
  }

}
