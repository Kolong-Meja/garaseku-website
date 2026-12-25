package com.faisalrmdhn.GaraseKu.model.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import com.faisalrmdhn.GaraseKu.util.Ulid;

@Entity
@Table(name = "sales_order_items")
public class SalesOrderItem extends DefaultEntity {
  @Id
  @Ulid
  @Column(name = "vsales_order_item_id", nullable = false, length = 50)
  private String salesOrderItemId;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "vsales_order_id", nullable = false)
  private SalesOrder salesOrder;

  @OneToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "vunit_id", nullable = false, unique = true)
  private MasterCarUnit unit;

  @Column(name = "vunit_price", nullable = false, precision = 19, scale = 2)
  private BigDecimal unitPrice;

  @Column(name = "vdiscount_amount", nullable = false, precision = 19, scale = 2)
  private BigDecimal discountAmount = BigDecimal.ZERO;

  @Column(name = "vsubtotal", nullable = false, precision = 19, scale = 2)
  private BigDecimal subtotal;

  public SalesOrderItem() {
  }

  public SalesOrderItem(String createdBy, LocalDateTime createdAt, String updatedBy, LocalDateTime updatedAt,
      String deletedBy, LocalDateTime deletedAt, String salesOrderItemId, SalesOrder salesOrder, MasterCarUnit unit,
      BigDecimal unitPrice, BigDecimal discountAmount, BigDecimal subtotal) {
    super(createdBy, createdAt, updatedBy, updatedAt, deletedBy, deletedAt);
    this.salesOrderItemId = salesOrderItemId;
    this.salesOrder = salesOrder;
    this.unit = unit;
    this.unitPrice = unitPrice;
    this.discountAmount = discountAmount;
    this.subtotal = subtotal;
  }

  public SalesOrderItem(String salesOrderItemId, SalesOrder salesOrder, MasterCarUnit unit, BigDecimal unitPrice,
      BigDecimal discountAmount, BigDecimal subtotal) {
    this.salesOrderItemId = salesOrderItemId;
    this.salesOrder = salesOrder;
    this.unit = unit;
    this.unitPrice = unitPrice;
    this.discountAmount = discountAmount;
    this.subtotal = subtotal;
  }

  public String getSalesOrderItemId() {
    return salesOrderItemId;
  }

  public void setSalesOrderItemId(String value) {
    salesOrderItemId = value;
  }

  public SalesOrder getSalesOrder() {
    return salesOrder;
  }

  public void setSalesOrder(SalesOrder value) {
    salesOrder = value;
  }

  public MasterCarUnit getUnit() {
    return unit;
  }

  public void setUnit(MasterCarUnit value) {
    unit = value;
  }

  public BigDecimal getUnitPrice() {
    return unitPrice;
  }

  public void setUnitPrice(BigDecimal value) {
    unitPrice = value;
  }

  public BigDecimal getDiscountAmount() {
    return discountAmount;
  }

  public void setDiscountAmount(BigDecimal value) {
    discountAmount = value;
  }

  public BigDecimal getSubtotal() {
    return subtotal;
  }

  public void setSubtotal(BigDecimal value) {
    subtotal = value;
  }
}
