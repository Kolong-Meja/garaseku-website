package com.faisalrmdhn.GaraseKu.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.faisalrmdhn.GaraseKu.model.dto.payloads.roles.CreateRoleRequest;
import com.faisalrmdhn.GaraseKu.model.dto.payloads.roles.UpdateRoleRequest;
import com.faisalrmdhn.GaraseKu.model.dto.payloads.users.CreateUserRequest;
import com.faisalrmdhn.GaraseKu.model.dto.payloads.users.UpdateUserRequest;
import com.faisalrmdhn.GaraseKu.model.dto.responses.ApiResponse;
import com.faisalrmdhn.GaraseKu.service.RoleService;
import com.faisalrmdhn.GaraseKu.service.UserService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/admin")
public class AdminController {
  private final RoleService roleService;
  private final UserService userService;

  public AdminController(RoleService roleService, UserService userService) {
    this.roleService = roleService;
    this.userService = userService;
  }

  @PostMapping("/roles")
  public ResponseEntity<ApiResponse> insertRole(HttpServletRequest httpServletRequest,
      @Valid @RequestBody(required = true) CreateRoleRequest createRoleRequest) {
    return roleService.createData(httpServletRequest, createRoleRequest);
  }

  @PatchMapping("/roles/{id}")
  public ResponseEntity<ApiResponse> updateRole(HttpServletRequest httpServletRequest, @PathVariable String id,
      @Valid @RequestBody(required = false) UpdateRoleRequest updateRoleRequest) {
    return roleService.updateData(httpServletRequest, updateRoleRequest, id);
  }

  @DeleteMapping("/roles/{id}")
  public ResponseEntity<ApiResponse> deleteRole(@PathVariable String id) {
    return roleService.deleteData(id);
  }

  @DeleteMapping("/roles/soft-delete/{id}")
  public ResponseEntity<ApiResponse> softDeleteRole(HttpServletRequest httpServletRequest, @PathVariable String id) {
    return roleService.softDeleteData(httpServletRequest, id);
  }

  @PostMapping("/users")
  public ResponseEntity<ApiResponse> insertUser(HttpServletRequest httpServletRequest,
      @Valid @RequestBody(required = true) CreateUserRequest createUserRequest) {
    return userService.createData(httpServletRequest, createUserRequest);
  }

  @PatchMapping("/users/{id}")
  public ResponseEntity<ApiResponse> updateUser(HttpServletRequest httpServletRequest, @PathVariable String id,
      @Valid @RequestBody(required = false) UpdateUserRequest updateUserRequest) {
    return userService.updateData(httpServletRequest, updateUserRequest, id);
  }

  @DeleteMapping("/users/{id}")
  public ResponseEntity<ApiResponse> deleteUser(@PathVariable String id) {
    return userService.deleteData(id);
  }

  @DeleteMapping("/users/soft-delete/{id}")
  public ResponseEntity<ApiResponse> softDeleteUser(HttpServletRequest httpServletRequest, @PathVariable String id) {
    return userService.softDeleteData(httpServletRequest, id);
  }
}
