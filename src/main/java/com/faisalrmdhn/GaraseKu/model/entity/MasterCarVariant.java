package com.faisalrmdhn.GaraseKu.model.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import com.faisalrmdhn.GaraseKu.util.Ulid;

@Entity
@Table(name = "master_car_variants")
public class MasterCarVariant extends DefaultEntity {
  @Id
  @Ulid
  @Column(name = "vvariant_id", nullable = false, length = 50)
  private String vvariantId;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "vmodel_id", nullable = false)
  private MasterCarModel model;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "vengine_id")
  private MasterEngine engine;

  @Column(name = "vvariant_code", nullable = false, unique = true, length = 30)
  private String vvariantCode;

  @Column(name = "vvariant_name", nullable = false, length = 100)
  private String vvariantName;

  @Column(name = "vyear", nullable = false)
  private Short year;

  @Column(name = "vbase_price", nullable = false, precision = 19, scale = 2)
  private BigDecimal basePrice;

  @Column(name = "vdescription")
  private String vdescription;

  @Column(name = "is_active", nullable = false)
  private boolean active = true;

  public MasterCarVariant() {
  }

  public MasterCarVariant(String createdBy, LocalDateTime createdAt, String updatedBy, LocalDateTime updatedAt,
      String deletedBy, LocalDateTime deletedAt, String vvariantId, MasterCarModel model, MasterEngine engine,
      String vvariantCode, String vvariantName, Short year, BigDecimal basePrice, String vdescription, boolean active) {
    super(createdBy, createdAt, updatedBy, updatedAt, deletedBy, deletedAt);
    this.vvariantId = vvariantId;
    this.model = model;
    this.engine = engine;
    this.vvariantCode = vvariantCode;
    this.vvariantName = vvariantName;
    this.year = year;
    this.basePrice = basePrice;
    this.vdescription = vdescription;
    this.active = active;
  }

  public MasterCarVariant(String vvariantId, MasterCarModel model, MasterEngine engine, String vvariantCode,
      String vvariantName, Short year, BigDecimal basePrice, String vdescription, boolean active) {
    this.vvariantId = vvariantId;
    this.model = model;
    this.engine = engine;
    this.vvariantCode = vvariantCode;
    this.vvariantName = vvariantName;
    this.year = year;
    this.basePrice = basePrice;
    this.vdescription = vdescription;
    this.active = active;
  }

  public String getVvariantId() {
    return vvariantId;
  }

  public void setVvariantId(String value) {
    vvariantId = value;
  }

  public MasterCarModel getModel() {
    return model;
  }

  public void setModel(MasterCarModel value) {
    model = value;
  }

  public MasterEngine getEngine() {
    return engine;
  }

  public void setEngine(MasterEngine value) {
    engine = value;
  }

  public String getVvariantCode() {
    return vvariantCode;
  }

  public void setVvariantCode(String value) {
    vvariantCode = value;
  }

  public String getVvariantName() {
    return vvariantName;
  }

  public void setVvariantName(String value) {
    vvariantName = value;
  }

  public Short getYear() {
    return year;
  }

  public void setYear(Short value) {
    year = value;
  }

  public BigDecimal getBasePrice() {
    return basePrice;
  }

  public void setBasePrice(BigDecimal value) {
    basePrice = value;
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
