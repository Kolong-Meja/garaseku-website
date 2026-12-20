package com.faisalrmdhn.GaraseKu.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.faisalrmdhn.GaraseKu.model.dto.payloads.PaginationRequest;
import com.faisalrmdhn.GaraseKu.model.dto.payloads.SearchRequest;
import com.faisalrmdhn.GaraseKu.model.dto.payloads.users.UpdateUserPasswordRequest;
import com.faisalrmdhn.GaraseKu.model.dto.payloads.users.UpdateUserRequest;
import com.faisalrmdhn.GaraseKu.model.dto.responses.ApiResponse;
import com.faisalrmdhn.GaraseKu.service.UserService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserController {
  private final UserService userService;

  public UserController(UserService userService) {
    this.userService = userService;
  }

  @GetMapping("/")
  public ResponseEntity<ApiResponse> getAll(
      @RequestParam(value = "q", required = false, defaultValue = "") String query,
      @ModelAttribute PaginationRequest paginationRequest) {
    SearchRequest searchRequest = new SearchRequest(query);
    return userService.findAll(searchRequest, paginationRequest);
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse> getOne(@PathVariable String id) {
    return userService.findById(id);
  }

  @PatchMapping("/{id}")
  public ResponseEntity<ApiResponse> update(HttpServletRequest httpServletRequest, @PathVariable String id,
      @Valid @RequestBody(required = false) UpdateUserRequest updateUserRequest) {
    return userService.updateData(httpServletRequest, updateUserRequest, id);
  }

  @PutMapping("/{id}/update-password")
  public ResponseEntity<ApiResponse> updatePassword(HttpServletRequest httpServletRequest, @PathVariable String id,
      @Valid @RequestBody(required = false) UpdateUserPasswordRequest updateUserPasswordRequest) {
    return userService.updatePassword(httpServletRequest, updateUserPasswordRequest, id);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse> delete(HttpServletRequest httpServletRequest, @PathVariable String id) {
    return userService.softDeleteData(httpServletRequest, id);
  }
}
