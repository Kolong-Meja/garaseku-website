package com.faisalrmdhn.GaraseKu.model.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

import com.faisalrmdhn.GaraseKu.util.Ulid;

@Entity
@Table(name = "master_customers")
public class MasterCustomer extends DefaultEntity {
  @Id
  @Ulid
  @Column(name = "vcustomer_id", nullable = false, length = 50)
  private String vcustomerId;

  @Column(name = "vcustomer_code", nullable = false, unique = true, length = 30)
  private String vcustomerCode;

  @Column(name = "vfullname", nullable = false, length = 150)
  private String fullname;

  @Column(name = "vemail", length = 100)
  private String email;

  @Column(name = "vphonenumber", nullable = false, length = 20)
  private String phoneNumber;

  @Column(name = "vid_number", length = 50)
  private String idNumber;

  @Column(name = "vaddress")
  private String address;

  @Column(name = "vcity", length = 100)
  private String city;

  @Column(name = "vnotes")
  private String notes;

  public MasterCustomer() {
  }

  public MasterCustomer(String createdBy, LocalDateTime createdAt, String updatedBy, LocalDateTime updatedAt,
      String deletedBy, LocalDateTime deletedAt, String vcustomerId, String vcustomerCode, String fullname,
      String email, String phoneNumber, String idNumber, String address, String city, String notes) {
    super(createdBy, createdAt, updatedBy, updatedAt, deletedBy, deletedAt);
    this.vcustomerId = vcustomerId;
    this.vcustomerCode = vcustomerCode;
    this.fullname = fullname;
    this.email = email;
    this.phoneNumber = phoneNumber;
    this.idNumber = idNumber;
    this.address = address;
    this.city = city;
    this.notes = notes;
  }

  public MasterCustomer(String vcustomerId, String vcustomerCode, String fullname, String email, String phoneNumber,
      String idNumber, String address, String city, String notes) {
    this.vcustomerId = vcustomerId;
    this.vcustomerCode = vcustomerCode;
    this.fullname = fullname;
    this.email = email;
    this.phoneNumber = phoneNumber;
    this.idNumber = idNumber;
    this.address = address;
    this.city = city;
    this.notes = notes;
  }

  public String getVcustomerId() {
    return vcustomerId;
  }

  public void setVcustomerId(String value) {
    vcustomerId = value;
  }

  public String getVcustomerCode() {
    return vcustomerCode;
  }

  public void setVcustomerCode(String value) {
    vcustomerCode = value;
  }

  public String getFullname() {
    return fullname;
  }

  public void setFullname(String value) {
    fullname = value;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String value) {
    email = value;
  }

  public String getPhoneNumber() {
    return phoneNumber;
  }

  public void setPhoneNumber(String value) {
    phoneNumber = value;
  }

  public String getIdNumber() {
    return idNumber;
  }

  public void setIdNumber(String value) {
    idNumber = value;
  }

  public String getAddress() {
    return address;
  }

  public void setAddress(String value) {
    address = value;
  }

  public String getCity() {
    return city;
  }

  public void setCity(String value) {
    city = value;
  }

  public String getNotes() {
    return notes;
  }

  public void setNotes(String value) {
    notes = value;
  }
}
