package com.faisalrmdhn.GaraseKu.service.impl;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.faisalrmdhn.GaraseKu.model.dto.CarBrandDTO;
import com.faisalrmdhn.GaraseKu.model.dto.payloads.PaginationRequest;
import com.faisalrmdhn.GaraseKu.model.dto.payloads.SearchRequest;
import com.faisalrmdhn.GaraseKu.model.dto.payloads.car_brands.CreateCarBrandRequest;
import com.faisalrmdhn.GaraseKu.model.dto.payloads.car_brands.UpdateCarBrandRequest;
import com.faisalrmdhn.GaraseKu.model.dto.responses.ApiResponse;
import com.faisalrmdhn.GaraseKu.model.dto.responses.PaginationResponse;
import com.faisalrmdhn.GaraseKu.model.entity.MasterCarBrand;
import com.faisalrmdhn.GaraseKu.model.entity.MasterRole;
import com.faisalrmdhn.GaraseKu.repository.MasterCarBrandRepository;
import com.faisalrmdhn.GaraseKu.service.CarBrandService;
import com.faisalrmdhn.GaraseKu.util.PagingResponseHelper;

import jakarta.servlet.http.HttpServletRequest;

@Service
public class CarBrandServiceImpl implements CarBrandService {

  private static final Logger LOGGER = LoggerFactory.getLogger(CarBrandServiceImpl.class);
  private static final ZoneId APPLICATION_ZONE = ZoneId.of("Asia/Jakarta");

  private static final int DEFAULT_PAGE = 0;
  private static final int DEFAULT_SIZE = 10;
  private static final int MAX_PAGE_SIZE = 100;

  private static final Map<String, String> CAR_BRAND_SORT_FIELDS = Map.of(
      "id", "vbrandId",
      "name", "vbrandName",
      "code", "vbrandCode",
      "createdAt", "createdAt",
      "updatedAt", "updatedAt");

  private final MasterCarBrandRepository masterCarBrandRepository;

  public CarBrandServiceImpl(MasterCarBrandRepository masterCarBrandRepository) {
    this.masterCarBrandRepository = masterCarBrandRepository;
  }

  @Override
  public ResponseEntity<ApiResponse> findAll(SearchRequest searchRequest, PaginationRequest paginationRequest) {
    LOGGER.info("Finding car brands");
    String query = searchRequest == null ? "" : searchRequest.query().trim();

    Pageable pageable = buildPageable(paginationRequest);
    Page<MasterCarBrand> carBrandPage = masterCarBrandRepository.searchCarBrands(
        query,
        pageable);

    if (carBrandPage.isEmpty()) {
      LOGGER.info("No car brands found");
      return PagingResponseHelper.response(
          HttpStatus.NOT_FOUND,
          "No car brands found",
          Collections.emptyList());
    }

    List<String> carBrandIds = carBrandPage.getContent()
        .stream()
        .map(MasterCarBrand::getVbrandId)
        .toList();

    List<MasterCarBrand> carBrands = masterCarBrandRepository.findAllByVbrandIdIn(carBrandIds);
    if (carBrands.isEmpty()) {
      LOGGER.info("No car brands with users found");
      return PagingResponseHelper.response(
          HttpStatus.NOT_FOUND,
          "No car brands with users found",
          Collections.emptyList());
    }

    Map<String, MasterCarBrand> carBrandsMap = carBrands
        .stream()
        .collect(Collectors.toMap(
            MasterCarBrand::getVbrandId,
            Function.identity()));

    List<CarBrandDTO> carBrandsDTO = carBrandPage.getContent()
        .stream()
        .map(carBrand -> CarBrandDTO.fromObject(
            carBrandsMap.get(carBrand.getVbrandId())))
        .toList();

    PaginationResponse<CarBrandDTO> paginationResponse = new PaginationResponse<>(
        carBrandsDTO,
        carBrandPage.getTotalPages(),
        carBrandPage.getTotalElements(),
        carBrandPage.getSize(),
        carBrandPage.getNumber(),
        carBrandPage.hasNext());

    LOGGER.info(
        "Car brands found: {}, page: {}, total pages: {}",
        carBrandPage.getNumberOfElements(),
        carBrandPage.getNumber(),
        carBrandPage.getTotalPages());
    return PagingResponseHelper.response(
        HttpStatus.OK,
        "Car brands found",
        paginationResponse);
  }

  @Override
  public ResponseEntity<ApiResponse> findById(String vbrandId) {
    LOGGER.info("Finding car by ID: {}", vbrandId);
    Optional<MasterCarBrand> carBrand = masterCarBrandRepository.findByVbrandId(vbrandId);
    if (carBrand == null) {
      LOGGER.info("Car brand not found with ID: {}", vbrandId);
      return PagingResponseHelper.response(
          HttpStatus.NOT_FOUND,
          "Car brand not found",
          Collections.emptyList());
    }
    LOGGER.info("Car brand found with ID: {}", vbrandId);
    return PagingResponseHelper.response(
        HttpStatus.OK,
        "Car brand found",
        CarBrandDTO.fromObject(carBrand.get()));
  }

  @Override
  public ResponseEntity<ApiResponse> createData(HttpServletRequest httpServletRequest,
      CreateCarBrandRequest createCarBrandRequest) {
    LOGGER.info("Creating new car brand");
    if (createCarBrandRequest == null) {
      LOGGER.warn("Create car brand request is null");
      return PagingResponseHelper.response(
          HttpStatus.BAD_REQUEST,
          "Invalid request data",
          Collections.emptyList());
    }

    LocalDateTime now = LocalDateTime.now(APPLICATION_ZONE);

    MasterCarBrand masterCarBrand = new MasterCarBrand();
    masterCarBrand.setVbrandName(createCarBrandRequest.vbrandName());
    masterCarBrand.setVbrandCode(createCarBrandRequest.vbrandCode());
    masterCarBrand.setVdescription(createCarBrandRequest.vdescription());
    masterCarBrand.setActive(createCarBrandRequest.active());
    masterCarBrand.setCreatedBy(httpServletRequest.getUserPrincipal().getName());
    masterCarBrand.setCreatedAt(now);

    try {
      masterCarBrandRepository.saveAndFlush(masterCarBrand);
    } catch (Exception e) {
      LOGGER.error("Error occurred while creating car brand", e);
      return PagingResponseHelper.response(
          HttpStatus.INTERNAL_SERVER_ERROR,
          "Error occurred while creating car brand",
          Collections.emptyList());
    }

    LOGGER.info("Car brand created successfully with ID: {}", masterCarBrand.getVbrandId());
    return PagingResponseHelper.response(HttpStatus.CREATED, "Car brand created successfully", masterCarBrand);
  }

  @Override
  public ResponseEntity<ApiResponse> updateData(HttpServletRequest httpServletRequest,
      UpdateCarBrandRequest updateCarBrandRequest, String vbrandId) {
    LOGGER.info("Updating car brand with ID: {}", vbrandId);
    Optional<MasterCarBrand> carBrand = masterCarBrandRepository.findById(vbrandId);
    if (carBrand == null) {
      LOGGER.info("Car brand not found with ID: {}", vbrandId);
      return PagingResponseHelper.response(
          HttpStatus.NOT_FOUND,
          "Car brand not found",
          Collections.emptyList());
    }

    MasterCarBrand masterCarBrand = carBrand.get();
    masterCarBrand.setVbrandName(updateCarBrandRequest.vbrandName());
    masterCarBrand.setVbrandCode(updateCarBrandRequest.vbrandCode());
    masterCarBrand.setVdescription(updateCarBrandRequest.vdescription());
    masterCarBrand.setActive(updateCarBrandRequest.active());

    try {
      masterCarBrandRepository.saveAndFlush(masterCarBrand);
    } catch (Exception e) {
      LOGGER.error("Error occurred while updating car brand", e);
      return PagingResponseHelper.response(
          HttpStatus.INTERNAL_SERVER_ERROR,
          "Error occurred while updating car brand",
          Collections.emptyList());
    }

    LOGGER.info("Car brand updated successfully with ID: {}", masterCarBrand.getVbrandId());
    return PagingResponseHelper.response(HttpStatus.OK, "Car brand updated successfully", masterCarBrand);
  }

  @Override
  public ResponseEntity<ApiResponse> deleteData(String vbrandId) {
    LOGGER.info("Deleting car brand with ID: {}", vbrandId);
    Optional<MasterCarBrand> carBrand = masterCarBrandRepository.findById(vbrandId);
    if (carBrand == null) {
      LOGGER.info("Car brand not found with ID: {}", vbrandId);
      return PagingResponseHelper.response(
          HttpStatus.NOT_FOUND,
          "Car brand not found",
          Collections.emptyList());
    }

    try {
      masterCarBrandRepository.delete(carBrand.get());
    } catch (Exception e) {
      LOGGER.error("Error occurred while deleting car brand", e);
      return PagingResponseHelper.response(
          HttpStatus.INTERNAL_SERVER_ERROR,
          "Error occurred while deleting car brand",
          Collections.emptyList());
    }

    LOGGER.info("Car brand deleted successfully with ID: {}", vbrandId);
    return PagingResponseHelper.response(HttpStatus.OK, "Car brand deleted successfully", Collections.emptyList());
  }

  @Override
  public ResponseEntity<ApiResponse> softDeleteData(HttpServletRequest httpServletRequest, String vbrandId) {
    LOGGER.info("Soft deleting car brand with ID: {}", vbrandId);
    Optional<MasterCarBrand> carBrand = masterCarBrandRepository.findById(vbrandId);
    if (carBrand == null) {
      LOGGER.info("Car brand not found with ID: {}", vbrandId);
      return PagingResponseHelper.response(
          HttpStatus.NOT_FOUND,
          "Car brand not found",
          Collections.emptyList());
    }

    MasterCarBrand masterCarBrand = carBrand.get();
    masterCarBrand.setDeletedBy(httpServletRequest.getUserPrincipal().getName());
    masterCarBrand.setDeletedAt(LocalDateTime.now(APPLICATION_ZONE));

    try {
      masterCarBrandRepository.saveAndFlush(masterCarBrand);
    } catch (Exception e) {
      LOGGER.error("Error occurred while soft deleting car brand", e);
      return PagingResponseHelper.response(
          HttpStatus.INTERNAL_SERVER_ERROR,
          "Error occurred while soft deleting car brand",
          Collections.emptyList());
    }

    LOGGER.info("Car brand soft deleted successfully with ID: {}", vbrandId);
    return PagingResponseHelper.response(HttpStatus.OK, "Car brand soft deleted successfully", Collections.emptyList());
  }

  private Pageable buildPageable(PaginationRequest paginationRequest) {
    int page = paginationRequest.page() == null
        ? DEFAULT_PAGE
        : Math.max(paginationRequest.page(), DEFAULT_PAGE);
    int size = paginationRequest.size() == null || paginationRequest.size() <= 0
        ? DEFAULT_SIZE
        : Math.min(paginationRequest.size(), MAX_PAGE_SIZE);

    String sortField = CAR_BRAND_SORT_FIELDS.getOrDefault(
        paginationRequest.sortField() == null ? "name" : paginationRequest.sortField(),
        "vbrandName");

    Sort.Direction direction = paginationRequest.direction() == null ? Sort.Direction.ASC
        : "desc".equalsIgnoreCase(paginationRequest.direction()) ? Sort.Direction.DESC : Sort.Direction.ASC;

    return PageRequest.of(
        page,
        size,
        Sort.by(direction, sortField));
  }
}
