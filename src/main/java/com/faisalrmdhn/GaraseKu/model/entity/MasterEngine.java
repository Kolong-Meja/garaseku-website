package com.faisalrmdhn.GaraseKu.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

import com.faisalrmdhn.GaraseKu.util.Ulid;

@Entity
@Table(name = "master_engines")
public class MasterEngine extends DefaultEntity {
  @Id
  @Ulid
  @Column(name = "vengine_id", nullable = false, length = 50)
  private String vengineId;

  @Column(name = "vengine_code", nullable = false, unique = true, length = 30)
  private String vengineCode;

  @Column(name = "vengine_name", nullable = false, length = 100)
  private String vengineName;

  @Column(name = "vfuel_type", nullable = false, length = 30)
  private String fuelType;

  @Column(name = "vengine_capacity_cc")
  private Integer engineCapacityCc;

  @Column(name = "vcylinder_count")
  private Short cylinderCount;

  @Column(name = "vtransmission_type", length = 30)
  private String transmissionType;

  @Column(name = "vdescription")
  private String vdescription;

  @Column(name = "is_active", nullable = false)
  private boolean active = true;

  public MasterEngine() {
  }

  public MasterEngine(String createdBy, LocalDateTime createdAt, String updatedBy, LocalDateTime updatedAt,
      String deletedBy, LocalDateTime deletedAt, String vengineId, String vengineCode, String vengineName,
      String fuelType, Integer engineCapacityCc, Short cylinderCount, String transmissionType, String vdescription,
      boolean active) {
    super(createdBy, createdAt, updatedBy, updatedAt, deletedBy, deletedAt);
    this.vengineId = vengineId;
    this.vengineCode = vengineCode;
    this.vengineName = vengineName;
    this.fuelType = fuelType;
    this.engineCapacityCc = engineCapacityCc;
    this.cylinderCount = cylinderCount;
    this.transmissionType = transmissionType;
    this.vdescription = vdescription;
    this.active = active;
  }

  public MasterEngine(String vengineId, String vengineCode, String vengineName, String fuelType,
      Integer engineCapacityCc, Short cylinderCount, String transmissionType, String vdescription, boolean active) {
    this.vengineId = vengineId;
    this.vengineCode = vengineCode;
    this.vengineName = vengineName;
    this.fuelType = fuelType;
    this.engineCapacityCc = engineCapacityCc;
    this.cylinderCount = cylinderCount;
    this.transmissionType = transmissionType;
    this.vdescription = vdescription;
    this.active = active;
  }

  public String getVengineId() {
    return vengineId;
  }

  public void setVengineId(String value) {
    vengineId = value;
  }

  public String getVengineCode() {
    return vengineCode;
  }

  public void setVengineCode(String value) {
    vengineCode = value;
  }

  public String getVengineName() {
    return vengineName;
  }

  public void setVengineName(String value) {
    vengineName = value;
  }

  public String getFuelType() {
    return fuelType;
  }

  public void setFuelType(String value) {
    fuelType = value;
  }

  public Integer getEngineCapacityCc() {
    return engineCapacityCc;
  }

  public void setEngineCapacityCc(Integer value) {
    engineCapacityCc = value;
  }

  public Short getCylinderCount() {
    return cylinderCount;
  }

  public void setCylinderCount(Short value) {
    cylinderCount = value;
  }

  public String getTransmissionType() {
    return transmissionType;
  }

  public void setTransmissionType(String value) {
    transmissionType = value;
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
