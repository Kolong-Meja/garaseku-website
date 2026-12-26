package com.faisalrmdhn.GaraseKu.model.dto.payloads.car_brands;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateCarBrandRequest(String vbrandCode, String vbrandName, String vdescription, boolean active) {
  public UpdateCarBrandRequest(
      @NotBlank(message = "Brand code cannot be blank") @Size(max = 30, message = "Brand code must not exceed 30 characters") String vbrandCode,
      @NotBlank(message = "Brand name cannot be blank") @Size(max = 100, message = "Brand name must not exceed 100 characters") String vbrandName,
      @Size(max = 255, message = "Description must not exceed 255 characters") String vdescription,
      boolean active) {
    this.vbrandCode = vbrandCode;
    this.vbrandName = vbrandName;
    this.vdescription = vdescription;
    this.active = active;
  }

}
