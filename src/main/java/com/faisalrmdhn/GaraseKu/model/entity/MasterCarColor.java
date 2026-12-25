package com.faisalrmdhn.GaraseKu.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

import com.faisalrmdhn.GaraseKu.util.Ulid;

@Entity
@Table(name = "master_car_colors")
public class MasterCarColor extends DefaultEntity {
  @Id
  @Ulid
  @Column(name = "vcolor_id", nullable = false, length = 50)
  private String vcolorId;

  @Column(name = "vcolor_code", nullable = false, unique = true, length = 30)
  private String vcolorCode;

  @Column(name = "vcolor_name", nullable = false, unique = true, length = 50)
  private String vcolorName;

  @Column(name = "vhex_code", length = 7)
  private String hexCode;

  @Column(name = "is_active", nullable = false)
  private boolean active = true;

  public MasterCarColor() {
  }

  public MasterCarColor(String createdBy, LocalDateTime createdAt, String updatedBy, LocalDateTime updatedAt,
      String deletedBy, LocalDateTime deletedAt, String vcolorId, String vcolorCode, String vcolorName, String hexCode,
      boolean active) {
    super(createdBy, createdAt, updatedBy, updatedAt, deletedBy, deletedAt);
    this.vcolorId = vcolorId;
    this.vcolorCode = vcolorCode;
    this.vcolorName = vcolorName;
    this.hexCode = hexCode;
    this.active = active;
  }

  public MasterCarColor(String vcolorId, String vcolorCode, String vcolorName, String hexCode, boolean active) {
    this.vcolorId = vcolorId;
    this.vcolorCode = vcolorCode;
    this.vcolorName = vcolorName;
    this.hexCode = hexCode;
    this.active = active;
  }

  public String getVcolorId() {
    return vcolorId;
  }

  public void setVcolorId(String value) {
    vcolorId = value;
  }

  public String getVcolorCode() {
    return vcolorCode;
  }

  public void setVcolorCode(String value) {
    vcolorCode = value;
  }

  public String getVcolorName() {
    return vcolorName;
  }

  public void setVcolorName(String value) {
    vcolorName = value;
  }

  public String getHexCode() {
    return hexCode;
  }

  public void setHexCode(String value) {
    hexCode = value;
  }

  public boolean isActive() {
    return active;
  }

  public void setActive(boolean value) {
    active = value;
  }
}
