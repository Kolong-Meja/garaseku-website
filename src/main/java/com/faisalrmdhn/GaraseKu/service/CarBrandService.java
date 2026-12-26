package com.faisalrmdhn.GaraseKu.service;

import org.springframework.http.ResponseEntity;

import com.faisalrmdhn.GaraseKu.model.dto.payloads.PaginationRequest;
import com.faisalrmdhn.GaraseKu.model.dto.payloads.SearchRequest;
import com.faisalrmdhn.GaraseKu.model.dto.payloads.car_brands.CreateCarBrandRequest;
import com.faisalrmdhn.GaraseKu.model.dto.payloads.car_brands.UpdateCarBrandRequest;
import com.faisalrmdhn.GaraseKu.model.dto.responses.ApiResponse;

import jakarta.servlet.http.HttpServletRequest;

public interface CarBrandService {
  ResponseEntity<ApiResponse> findAll(SearchRequest searchRequest, PaginationRequest paginationRequest);

  ResponseEntity<ApiResponse> findById(String vbrandId);

  ResponseEntity<ApiResponse> createData(HttpServletRequest httpServletRequest,
      CreateCarBrandRequest createCarBrandRequest);

  ResponseEntity<ApiResponse> updateData(HttpServletRequest httpServletRequest,
      UpdateCarBrandRequest updateCarBrandRequest, String vbrandId);

  ResponseEntity<ApiResponse> deleteData(String vbrandId);

  ResponseEntity<ApiResponse> softDeleteData(HttpServletRequest httpServletRequest, String vbrandId);
}
