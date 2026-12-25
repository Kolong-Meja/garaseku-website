package com.faisalrmdhn.GaraseKu.model.entity;

import java.time.LocalDateTime;
import jakarta.persistence.*;
import com.faisalrmdhn.GaraseKu.util.Ulid;

@Entity
@Table(name = "sales_test_drives")
public class SalesTestDrive extends DefaultEntity {
  @Id
  @Ulid
  @Column(name = "vtestdrive_id", nullable = false, length = 50)
  private String vtestDriveId;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "vlead_id")
  private SalesLead lead;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "vcustomer_id", nullable = false)
  private MasterCustomer customer;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "vunit_id", nullable = false)
  private MasterCarUnit unit;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "vassigned_to")
  private MasterUser assignedTo;

  @Column(name = "vscheduled_at", nullable = false)
  private LocalDateTime scheduledAt;

  @Column(name = "vcompleted_at")
  private LocalDateTime completedAt;

  @Column(name = "vstatus", nullable = false, length = 30)
  private String status = "SCHEDULED";

  @Column(name = "vfeedback")
  private String feedback;

  public SalesTestDrive() {
  }

  public SalesTestDrive(String vtestDriveId, SalesLead lead, MasterCustomer customer, MasterCarUnit unit,
      MasterUser assignedTo, LocalDateTime scheduledAt, LocalDateTime completedAt, String status, String feedback) {
    this.vtestDriveId = vtestDriveId;
    this.lead = lead;
    this.customer = customer;
    this.unit = unit;
    this.assignedTo = assignedTo;
    this.scheduledAt = scheduledAt;
    this.completedAt = completedAt;
    this.status = status;
    this.feedback = feedback;
  }

  public SalesTestDrive(String createdBy, LocalDateTime createdAt, String updatedBy, LocalDateTime updatedAt,
      String deletedBy, LocalDateTime deletedAt, String vtestDriveId, SalesLead lead, MasterCustomer customer,
      MasterCarUnit unit, MasterUser assignedTo, LocalDateTime scheduledAt, LocalDateTime completedAt, String status,
      String feedback) {
    super(createdBy, createdAt, updatedBy, updatedAt, deletedBy, deletedAt);
    this.vtestDriveId = vtestDriveId;
    this.lead = lead;
    this.customer = customer;
    this.unit = unit;
    this.assignedTo = assignedTo;
    this.scheduledAt = scheduledAt;
    this.completedAt = completedAt;
    this.status = status;
    this.feedback = feedback;
  }

  public String getVtestDriveId() {
    return vtestDriveId;
  }

  public void setVtestDriveId(String value) {
    vtestDriveId = value;
  }

  public SalesLead getLead() {
    return lead;
  }

  public void setLead(SalesLead value) {
    lead = value;
  }

  public MasterCustomer getCustomer() {
    return customer;
  }

  public void setCustomer(MasterCustomer value) {
    customer = value;
  }

  public MasterCarUnit getUnit() {
    return unit;
  }

  public void setUnit(MasterCarUnit value) {
    unit = value;
  }

  public MasterUser getAssignedTo() {
    return assignedTo;
  }

  public void setAssignedTo(MasterUser value) {
    assignedTo = value;
  }

  public LocalDateTime getScheduledAt() {
    return scheduledAt;
  }

  public void setScheduledAt(LocalDateTime value) {
    scheduledAt = value;
  }

  public LocalDateTime getCompletedAt() {
    return completedAt;
  }

  public void setCompletedAt(LocalDateTime value) {
    completedAt = value;
  }

  public String getStatus() {
    return status;
  }

  public void setStatus(String value) {
    status = value;
  }

  public String getFeedback() {
    return feedback;
  }

  public void setFeedback(String value) {
    feedback = value;
  }
}
