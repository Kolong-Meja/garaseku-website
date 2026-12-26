package com.faisalrmdhn.GaraseKu.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.faisalrmdhn.GaraseKu.model.dto.payloads.PaginationRequest;
import com.faisalrmdhn.GaraseKu.model.dto.payloads.SearchRequest;
import com.faisalrmdhn.GaraseKu.model.dto.payloads.car_brands.CreateCarBrandRequest;
import com.faisalrmdhn.GaraseKu.model.dto.payloads.car_brands.UpdateCarBrandRequest;
import com.faisalrmdhn.GaraseKu.model.dto.responses.ApiResponse;
import com.faisalrmdhn.GaraseKu.service.CarBrandService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/car-brands")
public class CarBrandController {
  private final CarBrandService carBrandService;

  public CarBrandController(CarBrandService carBrandService) {
    this.carBrandService = carBrandService;
  }

  @GetMapping("/")
  public ResponseEntity<ApiResponse> getAll(
      @RequestParam(value = "q", required = false, defaultValue = "") String query,
      @ModelAttribute PaginationRequest paginationRequest) {
    SearchRequest searchRequest = new SearchRequest(query);
    return carBrandService.findAll(searchRequest, paginationRequest);
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse> getOne(@PathVariable String id) {
    return carBrandService.findById(id);
  }

  @PostMapping("/")
  public ResponseEntity<ApiResponse> save(HttpServletRequest httpServletRequest,
      @Valid @RequestBody(required = true) CreateCarBrandRequest createCarBrandRequest) {
    return carBrandService.createData(httpServletRequest, createCarBrandRequest);
  }

  @PatchMapping("/{id}")
  public ResponseEntity<ApiResponse> update(
      HttpServletRequest httpServletRequest,
      @PathVariable String id,
      @Valid @RequestBody(required = false) UpdateCarBrandRequest updateCarBrandRequest) {
    return carBrandService.updateData(httpServletRequest, updateCarBrandRequest, id);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse> delete(HttpServletRequest httpServletRequest, @PathVariable String id) {
    return carBrandService.softDeleteData(httpServletRequest, id);
  }
}
