package com.faisalrmdhn.GaraseKu.model.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

import com.faisalrmdhn.GaraseKu.util.Ulid;

@Entity
@Table(name = "master_car_models")
public class MasterCarModel extends DefaultEntity {
  @Id
  @Ulid
  @Column(name = "vmodel_id", nullable = false, length = 50)
  private String vmodelId;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "vbrand_id", nullable = false)
  private MasterCarBrand brand;

  @Column(name = "vmodel_code", nullable = false, unique = true, length = 30)
  private String vmodelCode;

  @Column(name = "vmodel_name", nullable = false, length = 100)
  private String vmodelName;

  @Column(name = "vbody_type", length = 30)
  private String bodyType;

  @Column(name = "vdescription")
  private String vdescription;

  @Column(name = "is_active", nullable = false)
  private boolean active = true;

  public MasterCarModel() {
  }

  public MasterCarModel(String createdBy, LocalDateTime createdAt, String updatedBy, LocalDateTime updatedAt,
      String deletedBy, LocalDateTime deletedAt, String vmodelId, MasterCarBrand brand, String vmodelCode,
      String vmodelName, String bodyType, String vdescription, boolean active) {
    super(createdBy, createdAt, updatedBy, updatedAt, deletedBy, deletedAt);
    this.vmodelId = vmodelId;
    this.brand = brand;
    this.vmodelCode = vmodelCode;
    this.vmodelName = vmodelName;
    this.bodyType = bodyType;
    this.vdescription = vdescription;
    this.active = active;
  }

  public MasterCarModel(String vmodelId, MasterCarBrand brand, String vmodelCode, String vmodelName, String bodyType,
      String vdescription, boolean active) {
    this.vmodelId = vmodelId;
    this.brand = brand;
    this.vmodelCode = vmodelCode;
    this.vmodelName = vmodelName;
    this.bodyType = bodyType;
    this.vdescription = vdescription;
    this.active = active;
  }

  public String getVmodelId() {
    return vmodelId;
  }

  public void setVmodelId(String value) {
    vmodelId = value;
  }

  public MasterCarBrand getBrand() {
    return brand;
  }

  public void setBrand(MasterCarBrand value) {
    brand = value;
  }

  public String getVmodelCode() {
    return vmodelCode;
  }

  public void setVmodelCode(String value) {
    vmodelCode = value;
  }

  public String getVmodelName() {
    return vmodelName;
  }

  public void setVmodelName(String value) {
    vmodelName = value;
  }

  public String getBodyType() {
    return bodyType;
  }

  public void setBodyType(String value) {
    bodyType = value;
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
