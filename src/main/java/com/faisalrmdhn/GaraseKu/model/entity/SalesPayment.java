package com.faisalrmdhn.GaraseKu.model.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import com.faisalrmdhn.GaraseKu.util.Ulid;

@Entity
@Table(name = "sales_payments")
public class SalesPayment extends DefaultEntity {
  @Id
  @Ulid
  @Column(name = "vpayment_id", nullable = false, length = 50)
  private String paymentId;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "vsales_order_id", nullable = false)
  private SalesOrder salesOrder;

  @Column(name = "vpayment_number", nullable = false, unique = true, length = 30)
  private String paymentNumber;

  @Column(name = "vpayment_date", nullable = false)
  private LocalDate paymentDate;

  @Column(name = "vpayment_method", nullable = false, length = 30)
  private String paymentMethod;

  @Column(name = "vamount", nullable = false, precision = 19, scale = 2)
  private BigDecimal amount;

  @Column(name = "vreference_number", length = 100)
  private String referenceNumber;

  @Column(name = "vstatus", nullable = false, length = 30)
  private String status = "PENDING";

  @Column(name = "vnotes")
  private String notes;

  public SalesPayment() {
  }

  public SalesPayment(String createdBy, LocalDateTime createdAt, String updatedBy, LocalDateTime updatedAt,
      String deletedBy, LocalDateTime deletedAt, String paymentId, SalesOrder salesOrder, String paymentNumber,
      LocalDate paymentDate, String paymentMethod, BigDecimal amount, String referenceNumber, String status,
      String notes) {
    super(createdBy, createdAt, updatedBy, updatedAt, deletedBy, deletedAt);
    this.paymentId = paymentId;
    this.salesOrder = salesOrder;
    this.paymentNumber = paymentNumber;
    this.paymentDate = paymentDate;
    this.paymentMethod = paymentMethod;
    this.amount = amount;
    this.referenceNumber = referenceNumber;
    this.status = status;
    this.notes = notes;
  }

  public SalesPayment(String paymentId, SalesOrder salesOrder, String paymentNumber, LocalDate paymentDate,
      String paymentMethod, BigDecimal amount, String referenceNumber, String status, String notes) {
    this.paymentId = paymentId;
    this.salesOrder = salesOrder;
    this.paymentNumber = paymentNumber;
    this.paymentDate = paymentDate;
    this.paymentMethod = paymentMethod;
    this.amount = amount;
    this.referenceNumber = referenceNumber;
    this.status = status;
    this.notes = notes;
  }

  public String getPaymentId() {
    return paymentId;
  }

  public void setPaymentId(String value) {
    paymentId = value;
  }

  public SalesOrder getSalesOrder() {
    return salesOrder;
  }

  public void setSalesOrder(SalesOrder value) {
    salesOrder = value;
  }

  public String getPaymentNumber() {
    return paymentNumber;
  }

  public void setPaymentNumber(String value) {
    paymentNumber = value;
  }

  public LocalDate getPaymentDate() {
    return paymentDate;
  }

  public void setPaymentDate(LocalDate value) {
    paymentDate = value;
  }

  public String getPaymentMethod() {
    return paymentMethod;
  }

  public void setPaymentMethod(String value) {
    paymentMethod = value;
  }

  public BigDecimal getAmount() {
    return amount;
  }

  public void setAmount(BigDecimal value) {
    amount = value;
  }

  public String getReferenceNumber() {
    return referenceNumber;
  }

  public void setReferenceNumber(String value) {
    referenceNumber = value;
  }

  public String getStatus() {
    return status;
  }

  public void setStatus(String value) {
    status = value;
  }

  public String getNotes() {
    return notes;
  }

  public void setNotes(String value) {
    notes = value;
  }
}
