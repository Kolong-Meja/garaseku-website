package com.faisalrmdhn.GaraseKu.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

import com.faisalrmdhn.GaraseKu.util.Ulid;

@Entity
@Table(name = "master_car_brands")
public class MasterCarBrand extends DefaultEntity {

  @Id
  @Ulid
  @Column(name = "vbrand_id", nullable = false, length = 50)
  private String vbrandId;

  @Column(name = "vbrand_code", nullable = false, unique = true, length = 30)
  private String vbrandCode;

  @Column(name = "vbrand_name", nullable = false, unique = true, length = 100)
  private String vbrandName;

  @Column(name = "vdescription")
  private String vdescription;

  @Column(name = "is_active", nullable = false)
  private boolean active = true;

  public MasterCarBrand() {
  }

  public MasterCarBrand(String createdBy, LocalDateTime createdAt, String updatedBy, LocalDateTime updatedAt,
      String deletedBy, LocalDateTime deletedAt, String vbrandId, String vbrandCode, String vbrandName,
      String vdescription, boolean active) {
    super(createdBy, createdAt, updatedBy, updatedAt, deletedBy, deletedAt);
    this.vbrandId = vbrandId;
    this.vbrandCode = vbrandCode;
    this.vbrandName = vbrandName;
    this.vdescription = vdescription;
    this.active = active;
  }

  public MasterCarBrand(String vbrandId, String vbrandCode, String vbrandName, String vdescription, boolean active) {
    this.vbrandId = vbrandId;
    this.vbrandCode = vbrandCode;
    this.vbrandName = vbrandName;
    this.vdescription = vdescription;
    this.active = active;
  }

  public String getVbrandId() {
    return vbrandId;
  }

  public void setVbrandId(String value) {
    vbrandId = value;
  }

  public String getVbrandCode() {
    return vbrandCode;
  }

  public void setVbrandCode(String value) {
    vbrandCode = value;
  }

  public String getVbrandName() {
    return vbrandName;
  }

  public void setVbrandName(String value) {
    vbrandName = value;
  }

  public String getVdescription() {
    return vdescription;
  }

  public void setVdescription(String value) {
    vdescription = value;
  }

  public boolean isActive() {
    return active;
  }

  public void setActive(boolean value) {
    active = value;
  }
}
