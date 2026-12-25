package com.faisalrmdhn.GaraseKu.model.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import com.faisalrmdhn.GaraseKu.util.Ulid;

@Entity
@Table(name = "master_car_units")
public class MasterCarUnit extends DefaultEntity {
  @Id
  @Ulid
  @Column(name = "vunit_id", nullable = false, length = 50)
  private String vunitId;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "vvariant_id", nullable = false)
  private MasterCarVariant variant;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "vcolor_id")
  private MasterCarColor color;

  @Column(name = "vstock_number", nullable = false, unique = true, length = 50)
  private String stockNumber;

  @Column(name = "vvin_number", unique = true, length = 50)
  private String vinNumber;

  @Column(name = "venginenumber", unique = true, length = 50)
  private String engineNumber;

  @Column(name = "vproduction_year", nullable = false)
  private Short productionYear;

  @Column(name = "vkilometer", nullable = false)
  private int kilometer;

  @Column(name = "vpurchase_price", precision = 19, scale = 2)
  private BigDecimal purchasePrice;

  @Column(name = "vselling_price", precision = 19, scale = 2)
  private BigDecimal sellingPrice;

  @Column(name = "vstatus", nullable = false, length = 30)
  private String status = "AVAILABLE";

  @Column(name = "vacquired_at")
  private LocalDate acquiredAt;

  @Column(name = "vsold_at")
  private LocalDate soldAt;

  public MasterCarUnit() {
  }

  public MasterCarUnit(String createdBy, LocalDateTime createdAt, String updatedBy, LocalDateTime updatedAt,
      String deletedBy, LocalDateTime deletedAt, String vunitId, MasterCarVariant variant, MasterCarColor color,
      String stockNumber, String vinNumber, String engineNumber, Short productionYear, int kilometer,
      BigDecimal purchasePrice, BigDecimal sellingPrice, String status, LocalDate acquiredAt, LocalDate soldAt) {
    super(createdBy, createdAt, updatedBy, updatedAt, deletedBy, deletedAt);
    this.vunitId = vunitId;
    this.variant = variant;
    this.color = color;
    this.stockNumber = stockNumber;
    this.vinNumber = vinNumber;
    this.engineNumber = engineNumber;
    this.productionYear = productionYear;
    this.kilometer = kilometer;
    this.purchasePrice = purchasePrice;
    this.sellingPrice = sellingPrice;
    this.status = status;
    this.acquiredAt = acquiredAt;
    this.soldAt = soldAt;
  }

  public MasterCarUnit(String vunitId, MasterCarVariant variant, MasterCarColor color, String stockNumber,
      String vinNumber, String engineNumber, Short productionYear, int kilometer, BigDecimal purchasePrice,
      BigDecimal sellingPrice, String status, LocalDate acquiredAt, LocalDate soldAt) {
    this.vunitId = vunitId;
    this.variant = variant;
    this.color = color;
    this.stockNumber = stockNumber;
    this.vinNumber = vinNumber;
    this.engineNumber = engineNumber;
    this.productionYear = productionYear;
    this.kilometer = kilometer;
    this.purchasePrice = purchasePrice;
    this.sellingPrice = sellingPrice;
    this.status = status;
    this.acquiredAt = acquiredAt;
    this.soldAt = soldAt;
  }

  public String getVunitId() {
    return vunitId;
  }

  public void setVunitId(String value) {
    vunitId = value;
  }

  public MasterCarVariant getVariant() {
    return variant;
  }

  public void setVariant(MasterCarVariant value) {
    variant = value;
  }

  public MasterCarColor getColor() {
    return color;
  }

  public void setColor(MasterCarColor value) {
    color = value;
  }

  public String getStockNumber() {
    return stockNumber;
  }

  public void setStockNumber(String value) {
    stockNumber = value;
  }

  public String getVinNumber() {
    return vinNumber;
  }

  public void setVinNumber(String value) {
    vinNumber = value;
  }

  public String getEngineNumber() {
    return engineNumber;
  }

  public void setEngineNumber(String value) {
    engineNumber = value;
  }

  public Short getProductionYear() {
    return productionYear;
  }

  public void setProductionYear(Short value) {
    productionYear = value;
  }

  public int getKilometer() {
    return kilometer;
  }

  public void setKilometer(int value) {
    kilometer = value;
  }

  public BigDecimal getPurchasePrice() {
    return purchasePrice;
  }

  public void setPurchasePrice(BigDecimal value) {
    purchasePrice = value;
  }

  public BigDecimal getSellingPrice() {
    return sellingPrice;
  }

  public void setSellingPrice(BigDecimal value) {
    sellingPrice = value;
  }

  public String getStatus() {
    return status;
  }

  public void setStatus(String value) {
    status = value;
  }

  public LocalDate getAcquiredAt() {
    return acquiredAt;
  }

  public void setAcquiredAt(LocalDate value) {
    acquiredAt = value;
  }

  public LocalDate getSoldAt() {
    return soldAt;
  }

  public void setSoldAt(LocalDate value) {
    soldAt = value;
  }
}
