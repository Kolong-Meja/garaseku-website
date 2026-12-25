package com.faisalrmdhn.GaraseKu.model.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.Set;
import jakarta.persistence.*;
import com.faisalrmdhn.GaraseKu.util.Ulid;

@Entity
@Table(name = "sales_orders")
public class SalesOrder extends DefaultEntity {
  @Id
  @Ulid
  @Column(name = "vsales_order_id", nullable = false, length = 50)
  private String salesOrderId;

  @Column(name = "vsales_order_number", nullable = false, unique = true, length = 30)
  private String salesOrderNumber;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "vcustomer_id", nullable = false)
  private MasterCustomer customer;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "vsalesperson_id")
  private MasterUser salesperson;

  @Column(name = "vorder_date", nullable = false)
  private LocalDate orderDate;

  @Column(name = "vstatus", nullable = false, length = 30)
  private String status = "DRAFT";

  @Column(name = "vsubtotal", nullable = false, precision = 19, scale = 2)
  private BigDecimal subtotal = BigDecimal.ZERO;

  @Column(name = "vdiscount_amount", nullable = false, precision = 19, scale = 2)
  private BigDecimal discountAmount = BigDecimal.ZERO;

  @Column(name = "vtax_amount", nullable = false, precision = 19, scale = 2)
  private BigDecimal taxAmount = BigDecimal.ZERO;

  @Column(name = "vtotal_amount", nullable = false, precision = 19, scale = 2)
  private BigDecimal totalAmount = BigDecimal.ZERO;

  @Column(name = "vnotes")
  private String notes;

  @OneToMany(mappedBy = "salesOrder", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
  private Set<SalesOrderItem> items = new LinkedHashSet<>();

  @OneToMany(mappedBy = "salesOrder", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
  private Set<SalesPayment> payments = new LinkedHashSet<>();

  public SalesOrder() {
  }

  public SalesOrder(String createdBy, LocalDateTime createdAt, String updatedBy, LocalDateTime updatedAt,
      String deletedBy, LocalDateTime deletedAt, String salesOrderId, String salesOrderNumber, MasterCustomer customer,
      MasterUser salesperson, LocalDate orderDate, String status, BigDecimal subtotal, BigDecimal discountAmount,
      BigDecimal taxAmount, BigDecimal totalAmount, String notes, Set<SalesOrderItem> items,
      Set<SalesPayment> payments) {
    super(createdBy, createdAt, updatedBy, updatedAt, deletedBy, deletedAt);
    this.salesOrderId = salesOrderId;
    this.salesOrderNumber = salesOrderNumber;
    this.customer = customer;
    this.salesperson = salesperson;
    this.orderDate = orderDate;
    this.status = status;
    this.subtotal = subtotal;
    this.discountAmount = discountAmount;
    this.taxAmount = taxAmount;
    this.totalAmount = totalAmount;
    this.notes = notes;
    this.items = items;
    this.payments = payments;
  }

  public SalesOrder(String salesOrderId, String salesOrderNumber, MasterCustomer customer, MasterUser salesperson,
      LocalDate orderDate, String status, BigDecimal subtotal, BigDecimal discountAmount, BigDecimal taxAmount,
      BigDecimal totalAmount, String notes, Set<SalesOrderItem> items, Set<SalesPayment> payments) {
    this.salesOrderId = salesOrderId;
    this.salesOrderNumber = salesOrderNumber;
    this.customer = customer;
    this.salesperson = salesperson;
    this.orderDate = orderDate;
    this.status = status;
    this.subtotal = subtotal;
    this.discountAmount = discountAmount;
    this.taxAmount = taxAmount;
    this.totalAmount = totalAmount;
    this.notes = notes;
    this.items = items;
    this.payments = payments;
  }

  public String getSalesOrderId() {
    return salesOrderId;
  }

  public void setSalesOrderId(String value) {
    salesOrderId = value;
  }

  public String getSalesOrderNumber() {
    return salesOrderNumber;
  }

  public void setSalesOrderNumber(String value) {
    salesOrderNumber = value;
  }

  public MasterCustomer getCustomer() {
    return customer;
  }

  public void setCustomer(MasterCustomer value) {
    customer = value;
  }

  public MasterUser getSalesperson() {
    return salesperson;
  }

  public void setSalesperson(MasterUser value) {
    salesperson = value;
  }

  public LocalDate getOrderDate() {
    return orderDate;
  }

  public void setOrderDate(LocalDate value) {
    orderDate = value;
  }

  public String getStatus() {
    return status;
  }

  public void setStatus(String value) {
    status = value;
  }

  public BigDecimal getSubtotal() {
    return subtotal;
  }

  public void setSubtotal(BigDecimal value) {
    subtotal = value;
  }

  public BigDecimal getDiscountAmount() {
    return discountAmount;
  }

  public void setDiscountAmount(BigDecimal value) {
    discountAmount = value;
  }

  public BigDecimal getTaxAmount() {
    return taxAmount;
  }

  public void setTaxAmount(BigDecimal value) {
    taxAmount = value;
  }

  public BigDecimal getTotalAmount() {
    return totalAmount;
  }

  public void setTotalAmount(BigDecimal value) {
    totalAmount = value;
  }

  public String getNotes() {
    return notes;
  }

  public void setNotes(String value) {
    notes = value;
  }

  public Set<SalesOrderItem> getItems() {
    return items;
  }

  public void setItems(Set<SalesOrderItem> value) {
    items = value == null ? new LinkedHashSet<>() : value;
  }

  public Set<SalesPayment> getPayments() {
    return payments;
  }

  public void setPayments(Set<SalesPayment> value) {
    payments = value == null ? new LinkedHashSet<>() : value;
  }
}
