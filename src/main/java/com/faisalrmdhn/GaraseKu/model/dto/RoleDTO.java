package com.faisalrmdhn.GaraseKu.model.dto;

import java.util.List;

import com.faisalrmdhn.GaraseKu.model.entity.MasterRole;
import com.fasterxml.jackson.annotation.JsonInclude;

public record RoleDTO(String id, String name, String desc,
    @JsonInclude(JsonInclude.Include.NON_NULL) List<UserDTO> users) {

  public static RoleDTO fromObject(MasterRole masterRole) {
    return new RoleDTO(masterRole.getVroleId(), masterRole.getVroleName(), masterRole.getVroleDesc(),
        masterRole.getUsers().stream().map(UserDTO::fromObjectWithoutRoles).toList());
  }

  public static RoleDTO fromObjectWithoutUsers(MasterRole masterRole) {
    return new RoleDTO(masterRole.getVroleId(), masterRole.getVroleName(), masterRole.getVroleDesc(), null);
  }
}
