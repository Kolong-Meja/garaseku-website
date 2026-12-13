package com.faisalrmdhn.GaraseKu.model.dto;

import java.util.List;

import com.faisalrmdhn.GaraseKu.model.entity.MasterRole;
import com.fasterxml.jackson.annotation.JsonInclude;

public record RoleDTO(String id, String name, String desc,
    @JsonInclude(JsonInclude.Include.NON_NULL) List<UserDTO> users) {

  public static RoleDTO fromObject(MasterRole masterRole) {
    return new RoleDTO(masterRole.getVroleid(), masterRole.getVrolename(), masterRole.getVroledesc(),
        masterRole.getUsers().stream().map(UserDTO::fromObjectWithoutRoles).toList());
  }

  public static RoleDTO fromObjectWithoutUsers(MasterRole masterRole) {
    return new RoleDTO(masterRole.getVroleid(), masterRole.getVrolename(), masterRole.getVroledesc(), null);
  }
}
