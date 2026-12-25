package com.faisalrmdhn.GaraseKu.model.entity;

import java.time.LocalDateTime;
import jakarta.persistence.*;
import com.faisalrmdhn.GaraseKu.util.Ulid;

@Entity
@Table(name = "sales_leads")
public class SalesLead extends DefaultEntity {
  @Id
  @Ulid
  @Column(name = "vlead_id", nullable = false, length = 50)
  private String vleadId;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "vcustomer_id", nullable = false)
  private MasterCustomer customer;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "vassigned_to")
  private MasterUser assignedTo;

  @Column(name = "vsource", length = 30)
  private String source;

  @Column(name = "vstatus", nullable = false, length = 30)
  private String status = "NEW";

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "vinterested_variant_id")
  private MasterCarVariant interestedVariant;

  @Column(name = "vnotes")
  private String notes;

  @Column(name = "vnext_follow_up_at")
  private LocalDateTime nextFollowUpAt;

  public SalesLead() {
  }

  public SalesLead(String vleadId, MasterCustomer customer, MasterUser assignedTo, String source, String status,
      MasterCarVariant interestedVariant, String notes, LocalDateTime nextFollowUpAt) {
    this.vleadId = vleadId;
    this.customer = customer;
    this.assignedTo = assignedTo;
    this.source = source;
    this.status = status;
    this.interestedVariant = interestedVariant;
    this.notes = notes;
    this.nextFollowUpAt = nextFollowUpAt;
  }

  public SalesLead(String createdBy, LocalDateTime createdAt, String updatedBy, LocalDateTime updatedAt,
      String deletedBy, LocalDateTime deletedAt, String vleadId, MasterCustomer customer, MasterUser assignedTo,
      String source, String status, MasterCarVariant interestedVariant, String notes, LocalDateTime nextFollowUpAt) {
    super(createdBy, createdAt, updatedBy, updatedAt, deletedBy, deletedAt);
    this.vleadId = vleadId;
    this.customer = customer;
    this.assignedTo = assignedTo;
    this.source = source;
    this.status = status;
    this.interestedVariant = interestedVariant;
    this.notes = notes;
    this.nextFollowUpAt = nextFollowUpAt;
  }

  public String getVleadId() {
    return vleadId;
  }

  public void setVleadId(String value) {
    vleadId = value;
  }

  public MasterCustomer getCustomer() {
    return customer;
  }

  public void setCustomer(MasterCustomer value) {
    customer = value;
  }

  public MasterUser getAssignedTo() {
    return assignedTo;
  }

  public void setAssignedTo(MasterUser value) {
    assignedTo = value;
  }

  public String getSource() {
    return source;
  }

  public void setSource(String value) {
    source = value;
  }

  public String getStatus() {
    return status;
  }

  public void setStatus(String value) {
    status = value;
  }

  public MasterCarVariant getInterestedVariant() {
    return interestedVariant;
  }

  public void setInterestedVariant(MasterCarVariant value) {
    interestedVariant = value;
  }

  public String getNotes() {
    return notes;
  }

  public void setNotes(String value) {
    notes = value;
  }

  public LocalDateTime getNextFollowUpAt() {
    return nextFollowUpAt;
  }

  public void setNextFollowUpAt(LocalDateTime value) {
    nextFollowUpAt = value;
  }
}
