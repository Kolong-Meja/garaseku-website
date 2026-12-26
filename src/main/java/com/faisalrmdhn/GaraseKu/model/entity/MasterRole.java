package com.faisalrmdhn.GaraseKu.model.entity;

import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.Set;

import com.faisalrmdhn.GaraseKu.util.Ulid;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "master_roles", indexes = {
    @Index(name = "idx_master_roles_name", columnList = "vrole_name")
})
public class MasterRole extends DefaultEntity {
  @Id
  @Ulid
  @Column(name = "vrole_id", nullable = false, length = 50)
  private String vroleId;

  @Column(name = "vrole_name", nullable = false, length = 100)
  private String vroleName;

  @Column(name = "vrole_desc", nullable = true)
  private String vroleDesc;

  @ManyToMany(fetch = FetchType.LAZY, cascade = {
      CascadeType.PERSIST,
      CascadeType.MERGE
  }, mappedBy = "roles")
  private Set<MasterUser> users = new LinkedHashSet<>();

  public MasterRole() {
  }

  public MasterRole(String vroleId, String vroleName, String vroleDesc, Set<MasterUser> users) {
    this.vroleId = vroleId;
    this.vroleName = vroleName;
    this.vroleDesc = vroleDesc;
    setUsers(users);
  }

  public MasterRole(String createdBy, LocalDateTime createdAt, String updatedBy, LocalDateTime updatedAt,
      String deletedBy, LocalDateTime deletedAt,
      String vroleId, String vroleName, String vroleDesc, Set<MasterUser> users) {
    super(createdBy, createdAt, updatedBy, updatedAt, deletedBy, deletedAt);
    this.vroleId = vroleId;
    this.vroleName = vroleName;
    this.vroleDesc = vroleDesc;
    setUsers(users);
  }

  public String getVroleId() {
    return vroleId;
  }

  public void setVroleId(String vroleId) {
    this.vroleId = vroleId;
  }

  public String getVroleName() {
    return vroleName;
  }

  public void setVroleName(String vroleName) {
    this.vroleName = vroleName;
  }

  public String getVroleDesc() {
    return vroleDesc;
  }

  public void setVroleDesc(String vroleDesc) {
    this.vroleDesc = vroleDesc;
  }

  public Set<MasterUser> getUsers() {
    return users;
  }

  public void setUsers(Set<MasterUser> users) {
    this.users = users == null ? new LinkedHashSet<>() : users;
  }

  public void addUser(MasterUser user) {
    if (user != null && users.add(user) && !user.getRoles().contains(this)) {
      user.getRoles().add(this);
    }

  }

  public void removeUser(MasterUser user) {
    if (user != null && users.remove(user)) {
      user.getRoles().remove(this);
    }
  }

}
