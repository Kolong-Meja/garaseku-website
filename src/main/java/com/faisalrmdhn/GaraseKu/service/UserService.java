package com.faisalrmdhn.GaraseKu.service;

import org.springframework.http.ResponseEntity;

import com.faisalrmdhn.GaraseKu.model.dto.payloads.PaginationRequest;
import com.faisalrmdhn.GaraseKu.model.dto.payloads.SearchRequest;
import com.faisalrmdhn.GaraseKu.model.dto.payloads.users.CreateUserRequest;
import com.faisalrmdhn.GaraseKu.model.dto.payloads.users.UpdateUserPasswordRequest;
import com.faisalrmdhn.GaraseKu.model.dto.payloads.users.UpdateUserRequest;
import com.faisalrmdhn.GaraseKu.model.dto.responses.ApiResponse;

import jakarta.servlet.http.HttpServletRequest;

public interface UserService {
  ResponseEntity<ApiResponse> findAll(SearchRequest searchRequest, PaginationRequest paginationRequest);

  ResponseEntity<ApiResponse> findById(String vuserid);

  ResponseEntity<ApiResponse> findByUsername(String vusername);

  ResponseEntity<ApiResponse> findByEmail(String vemail);

  ResponseEntity<ApiResponse> findByRole(String role);

  ResponseEntity<ApiResponse> findByFullname(String vfullname);

  boolean usernameExists(String vusername);

  boolean emailExists(String vemail);

  ResponseEntity<ApiResponse> createData(HttpServletRequest httpServletRequest, CreateUserRequest createUserRequest);

  ResponseEntity<ApiResponse> updateData(HttpServletRequest httpServletRequest, UpdateUserRequest updateUserRequest,
      String vuserid);

  ResponseEntity<ApiResponse> updatePassword(HttpServletRequest httpServletRequest,
      UpdateUserPasswordRequest updateUserPasswordRequest, String vuserid);

  ResponseEntity<ApiResponse> deleteData(String vuserid);

  ResponseEntity<ApiResponse> softDeleteData(HttpServletRequest httpServletRequest, String vuserid);
}
