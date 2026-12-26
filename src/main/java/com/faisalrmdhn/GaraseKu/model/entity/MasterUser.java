package com.faisalrmdhn.GaraseKu.model.entity;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.stream.Collectors;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.faisalrmdhn.GaraseKu.util.Ulid;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "master_users", indexes = {
    @Index(name = "idx_master_users_phone_number", columnList = "vphone_number"),
    @Index(name = "idx_master_users_email", columnList = "vemail"),
    @Index(name = "idx_master_users_username", columnList = "vusername")
})
public class MasterUser extends DefaultEntity implements UserDetails {

  @Id
  @Ulid
  @Column(name = "vuser_id", nullable = false, length = 50)
  private String vuserId;

  @Column(name = "vusername", nullable = false, unique = true, length = 100)
  private String vusername;

  @Column(name = "vemail", nullable = false, unique = true, length = 100)
  private String vemail;

  @Column(name = "vphone_number", nullable = true, length = 20)
  private String vphoneNumber;

  @Column(name = "vpassword", nullable = false, length = 100)
  private String vpassword;

  @Column(name = "vfullname", nullable = true, length = 150)
  private String vfullname;

  @ManyToMany(fetch = FetchType.LAZY, cascade = {
      CascadeType.PERSIST,
      CascadeType.MERGE
  })
  @JoinTable(name = "master_user_roles", joinColumns = @JoinColumn(name = "vuser_id", referencedColumnName = "vuser_id", nullable = false), inverseJoinColumns = @JoinColumn(name = "vrole_id", referencedColumnName = "vrole_id", nullable = false))
  private Set<MasterRole> roles = new LinkedHashSet<>();

  @OneToMany(mappedBy = "masterUser", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
  private Set<MasterUserSetting> settings = new LinkedHashSet<>();

  public MasterUser() {
  }

  public MasterUser(String vuserId, String vusername, String vemail, String vphoneNumber,
      String vpassword, String vfullname, Set<MasterRole> roles) {
    this.vuserId = vuserId;
    this.vusername = vusername;
    this.vemail = vemail;
    this.vphoneNumber = vphoneNumber;
    this.vpassword = vpassword;
    this.vfullname = vfullname;
    setRoles(roles);
  }

  public MasterUser(String createdBy, LocalDateTime createdAt, String updatedBy, LocalDateTime updatedAt,
      String deletedBy, LocalDateTime deletedAt,
      String vuserId, String vusername, String vemail, String vphoneNumber, String vpassword,
      String vfullname, Set<MasterRole> roles) {
    super(createdBy, createdAt, updatedBy, updatedAt, deletedBy, deletedAt);
    this.vuserId = vuserId;
    this.vusername = vusername;
    this.vemail = vemail;
    this.vphoneNumber = vphoneNumber;
    this.vpassword = vpassword;
    this.vfullname = vfullname;
    setRoles(roles);
  }

  public String getVuserId() {
    return vuserId;
  }

  public void setVuserId(String vuserId) {
    this.vuserId = vuserId;
  }

  public String getVusername() {
    return vusername;
  }

  public void setVusername(String vusername) {
    this.vusername = vusername;
  }

  public String getVemail() {
    return vemail;
  }

  public void setVemail(String vemail) {
    this.vemail = vemail;
  }

  public String getVphoneNumber() {
    return vphoneNumber;
  }

  public void setVphoneNumber(String vphoneNumber) {
    this.vphoneNumber = vphoneNumber;
  }

  public String getVpassword() {
    return vpassword;
  }

  public void setVpassword(String vpassword) {
    this.vpassword = vpassword;
  }

  public String getVfullname() {
    return vfullname;
  }

  public void setVfullname(String vfullname) {
    this.vfullname = vfullname;
  }

  public Set<MasterRole> getRoles() {
    return roles;
  }

  public void setRoles(Set<MasterRole> roles) {
    this.roles.forEach(role -> role.getUsers().remove(this));
    this.roles.clear();
    if (roles != null) {
      roles.forEach(this::addRole);
    }
  }

  public void addRole(MasterRole role) {
    if (role != null && roles.add(role)) {
      role.getUsers().add(this);
    }
  }

  public void removeRole(MasterRole role) {
    if (role != null && roles.remove(role)) {
      role.getUsers().remove(this);
    }
  }

  public Set<MasterUserSetting> getSettings() {
    return settings;
  }

  public void setSettings(Set<MasterUserSetting> settings) {
    this.settings.forEach(setting -> setting.setMasterUser(null));
    this.settings.clear();
    if (settings != null) {
      settings.forEach(this::addSetting);
    }
  }

  public void addSetting(MasterUserSetting setting) {
    if (setting != null && settings.add(setting) && setting.getMasterUser() != this) {
      setting.setMasterUser(this);
    }
  }

  public void removeSetting(MasterUserSetting setting) {
    if (setting != null && settings.remove(setting) && setting.getMasterUser() == this) {
      setting.setMasterUser(null);
    }
  }

  @Override
  public Collection<? extends GrantedAuthority> getAuthorities() {
    return roles.stream()
        .map(role -> new SimpleGrantedAuthority("ROLE_" + role.getVroleName().toUpperCase()))
        .collect(Collectors.toSet());
  }

  @Override
  public @Nullable String getPassword() {
    return vpassword;
  }

  @Override
  public String getUsername() {
    return vemail;
  }

  @Override
  public boolean isAccountNonExpired() {
    return true;
  }

  @Override
  public boolean isAccountNonLocked() {
    return true;
  }

  @Override
  public boolean isCredentialsNonExpired() {
    return true;
  }

  @Override
  public boolean isEnabled() {
    return true;
  }
}
