package com.faisalrmdhn.GaraseKu.model.entity;

import java.time.LocalDateTime;

import com.faisalrmdhn.GaraseKu.util.Ulid;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "master_user_settings", uniqueConstraints = {
    @UniqueConstraint(name = "uk_master_user_settings_user_key", columnNames = { "vuser_id", "vsetting_key" })
}, indexes = {
    @Index(name = "idx_master_user_settings_user", columnList = "vuser_id"),
    @Index(name = "idx_master_user_settings_key", columnList = "vsetting_key")
})
public class MasterUserSetting extends DefaultEntity {
  @Id
  @Ulid
  @Column(name = "vusersetting_id", nullable = false, length = 50)
  private String vusersettingId;

  @JsonIgnore
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "vuser_id", referencedColumnName = "vuser_id", nullable = false)
  private MasterUser masterUser;

  @Column(name = "vsetting_key", nullable = false, length = 100)
  private String vsettingKey;

  @Column(name = "vsetting_value", nullable = false, length = 1000)
  private String vsettingValue;

  public MasterUserSetting() {
  }

  public MasterUserSetting(String vusersettingId, MasterUser masterUser, String vsettingKey, String vsettingValue) {
    this.vusersettingId = vusersettingId;
    this.masterUser = masterUser;
    this.vsettingKey = vsettingKey;
    this.vsettingValue = vsettingValue;
  }

  public MasterUserSetting(String createdBy, LocalDateTime createdAt, String updatedBy, LocalDateTime updatedAt,
      String deletedBy, LocalDateTime deletedAt,
      String vusersettingId, MasterUser masterUser, String vsettingKey, String vsettingValue) {
    super(createdBy, createdAt, updatedBy, updatedAt, deletedBy, deletedAt);
    this.vusersettingId = vusersettingId;
    this.masterUser = masterUser;
    this.vsettingKey = vsettingKey;
    this.vsettingValue = vsettingValue;
  }

  public String getVusersettingId() {
    return vusersettingId;
  }

  public void setVusersettingId(String vusersettingId) {
    this.vusersettingId = vusersettingId;
  }

  public MasterUser getMasterUser() {
    return masterUser;
  }

  public void setMasterUser(MasterUser masterUser) {
    this.masterUser = masterUser;
    if (masterUser != null && !masterUser.getSettings().contains(this)) {
      masterUser.getSettings().add(this);
    }
  }

  public String getVsettingKey() {
    return vsettingKey;
  }

  public void setVsettingKey(String vsettingKey) {
    this.vsettingKey = vsettingKey;
  }

  public String getVsettingValue() {
    return vsettingValue;
  }

  public void setVsettingValue(String vsettingValue) {
    this.vsettingValue = vsettingValue;
  }
}
