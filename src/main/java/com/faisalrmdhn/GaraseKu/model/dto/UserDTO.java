package com.faisalrmdhn.GaraseKu.model.dto;

import java.util.List;

import com.faisalrmdhn.GaraseKu.model.entity.MasterUser;
import com.fasterxml.jackson.annotation.JsonInclude;

public record UserDTO(String id,
    String username,
    String email,
    String phoneNumber,
    String fullname,
    @JsonInclude(JsonInclude.Include.NON_NULL) List<RoleDTO> roles) {
  public UserDTO(String id,
      String username,
      String email,
      String phoneNumber,
      String fullname,
      List<RoleDTO> roles) {
    this.id = id;
    this.username = username;
    this.email = email;
    this.phoneNumber = phoneNumber;
    this.fullname = fullname;
    this.roles = roles;
  }

  public static final UserDTO fromObject(MasterUser masterUser) {
    return new UserDTO(masterUser.getVuserId(), masterUser.getVusername(), masterUser.getVemail(),
        masterUser.getVphoneNumber(), masterUser.getVfullname(),
        masterUser.getRoles().stream().map(RoleDTO::fromObjectWithoutUsers).toList());
  }

  public static final UserDTO fromObjectWithoutRoles(MasterUser masterUser) {
    return new UserDTO(masterUser.getVuserId(), masterUser.getVusername(), masterUser.getVemail(),
        masterUser.getVphoneNumber(), masterUser.getVfullname(), null);
  }
}
