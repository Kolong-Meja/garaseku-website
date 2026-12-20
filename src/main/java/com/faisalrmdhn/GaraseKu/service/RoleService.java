package com.faisalrmdhn.GaraseKu.service;

import org.springframework.http.ResponseEntity;

import com.faisalrmdhn.GaraseKu.model.dto.payloads.PaginationRequest;
import com.faisalrmdhn.GaraseKu.model.dto.payloads.SearchRequest;
import com.faisalrmdhn.GaraseKu.model.dto.payloads.roles.CreateRoleRequest;
import com.faisalrmdhn.GaraseKu.model.dto.payloads.roles.UpdateRoleRequest;
import com.faisalrmdhn.GaraseKu.model.dto.responses.ApiResponse;

import jakarta.servlet.http.HttpServletRequest;

public interface RoleService {
  ResponseEntity<ApiResponse> findAll(SearchRequest searchRequest, PaginationRequest paginationRequest);

  ResponseEntity<ApiResponse> findById(String vuserid);

  ResponseEntity<ApiResponse> createData(HttpServletRequest httpServletRequest, CreateRoleRequest createRoleRequest);

  ResponseEntity<ApiResponse> updateData(HttpServletRequest httpServletRequest, UpdateRoleRequest updateRoleRequest,
      String vroleid);

  ResponseEntity<ApiResponse> deleteData(String vroleid);

  ResponseEntity<ApiResponse> softDeleteData(HttpServletRequest httpServletRequest, String vroleid);
}
