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
import org.springframework.transaction.annotation.Transactional;

import com.faisalrmdhn.GaraseKu.model.dto.RoleDTO;
import com.faisalrmdhn.GaraseKu.model.dto.payloads.PaginationRequest;
import com.faisalrmdhn.GaraseKu.model.dto.payloads.SearchRequest;
import com.faisalrmdhn.GaraseKu.model.dto.payloads.roles.CreateRoleRequest;
import com.faisalrmdhn.GaraseKu.model.dto.payloads.roles.UpdateRoleRequest;
import com.faisalrmdhn.GaraseKu.model.dto.responses.ApiResponse;
import com.faisalrmdhn.GaraseKu.model.dto.responses.PaginationResponse;
import com.faisalrmdhn.GaraseKu.model.entity.MasterRole;
import com.faisalrmdhn.GaraseKu.repository.MasterRoleRepository;
import com.faisalrmdhn.GaraseKu.service.RoleService;
import com.faisalrmdhn.GaraseKu.util.PagingResponseHelper;

import jakarta.servlet.http.HttpServletRequest;

@Service
public class RoleServiceImpl implements RoleService {

  private static final Logger LOGGER = LoggerFactory.getLogger(RoleServiceImpl.class);
  private static final ZoneId APPLICATION_ZONE = ZoneId.of("Asia/Jakarta");

  private static final int DEFAULT_PAGE = 0;
  private static final int DEFAULT_SIZE = 10;
  private static final int MAX_PAGE_SIZE = 100;

  private static final Map<String, String> ROLE_SORT_FIELDS = Map.of(
      "id", "vroleId",
      "name", "vroleName",
      "createdAt", "createdAt",
      "updatedAt", "updatedAt");

  private final MasterRoleRepository masterRoleRepository;

  public RoleServiceImpl(MasterRoleRepository masterRoleRepository) {
    this.masterRoleRepository = masterRoleRepository;
  }

  @Override
  @Transactional(readOnly = true)
  public ResponseEntity<ApiResponse> findAll(
      SearchRequest searchRequest,
      PaginationRequest paginationRequest) {
    LOGGER.info("Finding roles");
    String query = searchRequest == null ? "" : searchRequest.query().trim();

    Pageable pageable = buildPageable(paginationRequest);
    Page<MasterRole> rolePage = masterRoleRepository.searchRoles(
        query,
        pageable);

    if (rolePage.isEmpty()) {
      LOGGER.info("No roles found");
      return PagingResponseHelper.response(
          HttpStatus.NOT_FOUND,
          "No roles found",
          Collections.emptyList());
    }

    List<String> roleIds = rolePage.getContent()
        .stream()
        .map(MasterRole::getVroleId)
        .toList();

    List<MasterRole> rolesWithUsers = masterRoleRepository.findAllWithUsersByVroleIdIn(roleIds);
    if (rolesWithUsers.isEmpty()) {
      LOGGER.info("No roles with users found");
      return PagingResponseHelper.response(
          HttpStatus.NOT_FOUND,
          "No roles with users found",
          Collections.emptyList());
    }

    Map<String, MasterRole> rolesMap = rolesWithUsers
        .stream()
        .collect(Collectors.toMap(
            MasterRole::getVroleId,
            Function.identity()));

    List<RoleDTO> roles = rolePage.getContent()
        .stream()
        .map(role -> RoleDTO.fromObject(
            rolesMap.get(role.getVroleId())))
        .toList();

    PaginationResponse<RoleDTO> paginationResponse = new PaginationResponse<>(
        roles,
        rolePage.getTotalPages(),
        rolePage.getTotalElements(),
        rolePage.getSize(),
        rolePage.getNumber(),
        rolePage.hasNext());

    LOGGER.info(
        "Roles found: {}, page: {}, total pages: {}",
        rolePage.getNumberOfElements(),
        rolePage.getNumber(),
        rolePage.getTotalPages());
    return PagingResponseHelper.response(
        HttpStatus.OK,
        "Roles found",
        paginationResponse);
  }

  @Override
  public ResponseEntity<ApiResponse> findById(String vroleid) {
    LOGGER.info("Finding role by ID: {}", vroleid);
    Optional<MasterRole> role = masterRoleRepository.findByIdWithUsers(vroleid);
    if (role == null) {
      LOGGER.info("Role not found with ID: {}", vroleid);
      return PagingResponseHelper.response(
          HttpStatus.NOT_FOUND,
          "Role not found",
          Collections.emptyList());
    }
    LOGGER.info("Role found with ID: {}", vroleid);
    return PagingResponseHelper.response(
        HttpStatus.OK,
        "Role found",
        RoleDTO.fromObject(role.get()));
  }

  @Override
  public ResponseEntity<ApiResponse> createData(HttpServletRequest httpServletRequest,
      CreateRoleRequest createRoleRequest) {
    LOGGER.info("Creating new role");
    if (createRoleRequest == null) {
      LOGGER.warn("Create role request is null");
      return PagingResponseHelper.response(
          HttpStatus.BAD_REQUEST,
          "Invalid request data",
          Collections.emptyList());
    }

    LocalDateTime now = LocalDateTime.now(APPLICATION_ZONE);

    MasterRole masterRole = new MasterRole();
    masterRole.setVroleName(createRoleRequest.name());
    masterRole.setVroleDesc(createRoleRequest.desc());
    masterRole.setCreatedBy(httpServletRequest.getUserPrincipal().getName());
    masterRole.setCreatedAt(now);

    try {
      masterRoleRepository.saveAndFlush(masterRole);
    } catch (Exception e) {
      LOGGER.error("Error occurred while creating role", e);
      return PagingResponseHelper.response(
          HttpStatus.INTERNAL_SERVER_ERROR,
          "Error occurred while creating role",
          Collections.emptyList());
    }
    LOGGER.info("Role created successfully with ID: {}", masterRole.getVroleId());
    return PagingResponseHelper.response(HttpStatus.CREATED, "Role created successfully", masterRole);
  }

  @Override
  public ResponseEntity<ApiResponse> updateData(HttpServletRequest httpServletRequest,
      UpdateRoleRequest updateRoleRequest, String vroleid) {
    LOGGER.info("Updating role with ID: {}", vroleid);
    Optional<MasterRole> role = masterRoleRepository.findById(vroleid);
    if (role == null) {
      LOGGER.info("Role not found with ID: {}", vroleid);
      return PagingResponseHelper.response(
          HttpStatus.NOT_FOUND,
          "Role not found",
          Collections.emptyList());
    }
    MasterRole masterRole = role.get();
    masterRole.setVroleName(updateRoleRequest.name());
    masterRole.setVroleDesc(updateRoleRequest.desc());
    try {
      masterRoleRepository.saveAndFlush(masterRole);
    } catch (Exception e) {
      LOGGER.error("Error occurred while updating role", e);
      return PagingResponseHelper.response(
          HttpStatus.INTERNAL_SERVER_ERROR,
          "Error occurred while updating role",
          Collections.emptyList());
    }
    LOGGER.info("Role updated successfully with ID: {}", masterRole.getVroleId());
    return PagingResponseHelper.response(HttpStatus.OK, "Role updated successfully", masterRole);
  }

  @Override
  public ResponseEntity<ApiResponse> deleteData(String vroleid) {
    LOGGER.info("Deleting role with ID: {}", vroleid);
    Optional<MasterRole> role = masterRoleRepository.findById(vroleid);
    if (role == null) {
      LOGGER.info("Role not found with ID: {}", vroleid);
      return PagingResponseHelper.response(
          HttpStatus.NOT_FOUND,
          "Role not found",
          Collections.emptyList());
    }
    try {
      masterRoleRepository.delete(role.get());
    } catch (Exception e) {
      LOGGER.error("Error occurred while deleting role", e);
      return PagingResponseHelper.response(
          HttpStatus.INTERNAL_SERVER_ERROR,
          "Error occurred while deleting role",
          Collections.emptyList());
    }
    LOGGER.info("Role deleted successfully with ID: {}", vroleid);
    return PagingResponseHelper.response(HttpStatus.OK, "Role deleted successfully", Collections.emptyList());
  }

  @Override
  public ResponseEntity<ApiResponse> softDeleteData(HttpServletRequest httpServletRequest, String vroleid) {
    LOGGER.info("Soft deleting role with ID: {}", vroleid);
    Optional<MasterRole> role = masterRoleRepository.findById(vroleid);
    if (role == null) {
      LOGGER.info("Role not found with ID: {}", vroleid);
      return PagingResponseHelper.response(
          HttpStatus.NOT_FOUND,
          "Role not found",
          Collections.emptyList());
    }
    MasterRole masterRole = role.get();
    masterRole.setDeletedBy(httpServletRequest.getUserPrincipal().getName());
    masterRole.setDeletedAt(LocalDateTime.now(APPLICATION_ZONE));
    try {
      masterRoleRepository.saveAndFlush(masterRole);
    } catch (Exception e) {
      LOGGER.error("Error occurred while soft deleting role", e);
      return PagingResponseHelper.response(
          HttpStatus.INTERNAL_SERVER_ERROR,
          "Error occurred while soft deleting role",
          Collections.emptyList());
    }
    LOGGER.info("Role soft deleted successfully with ID: {}", vroleid);
    return PagingResponseHelper.response(HttpStatus.OK, "Role soft deleted successfully", Collections.emptyList());
  }

  private Pageable buildPageable(PaginationRequest paginationRequest) {
    int page = paginationRequest.page() == null
        ? DEFAULT_PAGE
        : Math.max(paginationRequest.page(), DEFAULT_PAGE);
    int size = paginationRequest.size() == null || paginationRequest.size() <= 0
        ? DEFAULT_SIZE
        : Math.min(paginationRequest.size(), MAX_PAGE_SIZE);

    String sortField = ROLE_SORT_FIELDS.getOrDefault(
        paginationRequest.sortField() == null ? "name" : paginationRequest.sortField(),
        "vroleName");

    Sort.Direction direction = paginationRequest.direction() == null ? Sort.Direction.ASC
        : "desc".equalsIgnoreCase(paginationRequest.direction()) ? Sort.Direction.DESC : Sort.Direction.ASC;

    return PageRequest.of(
        page,
        size,
        Sort.by(direction, sortField));
  }
}
