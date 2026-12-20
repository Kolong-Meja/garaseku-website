package com.faisalrmdhn.GaraseKu.service.impl;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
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
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.faisalrmdhn.GaraseKu.model.dto.UserDTO;
import com.faisalrmdhn.GaraseKu.model.dto.payloads.PaginationRequest;
import com.faisalrmdhn.GaraseKu.model.dto.payloads.SearchRequest;
import com.faisalrmdhn.GaraseKu.model.dto.payloads.users.CreateUserRequest;
import com.faisalrmdhn.GaraseKu.model.dto.payloads.users.UpdateUserPasswordRequest;
import com.faisalrmdhn.GaraseKu.model.dto.payloads.users.UpdateUserRequest;
import com.faisalrmdhn.GaraseKu.model.dto.responses.ApiResponse;
import com.faisalrmdhn.GaraseKu.model.dto.responses.PaginationResponse;
import com.faisalrmdhn.GaraseKu.model.entity.MasterUser;
import com.faisalrmdhn.GaraseKu.repository.MasterUserRepository;
import com.faisalrmdhn.GaraseKu.service.UserService;
import com.faisalrmdhn.GaraseKu.util.PagingResponseHelper;

import jakarta.servlet.http.HttpServletRequest;

@Service
public class UserServiceImpl implements UserService {

  private static final Logger LOGGER = LoggerFactory.getLogger(UserServiceImpl.class);
  private static final ZoneId APPLICATION_ZONE = ZoneId.of("Asia/Jakarta");
  private final PasswordEncoder passwordEncoder;
  private static final int DEFAULT_PAGE = 0;
  private static final int DEFAULT_SIZE = 10;
  private static final int MAX_PAGE_SIZE = 100;
  private static final Map<String, String> USER_SORT_FIELDS = Map.of(
      "id", "vuserid",
      "username", "vusername",
      "email", "vemail",
      "phoneNumber", "vphonenumber",
      "fullname", "vfullname");

  private final MasterUserRepository masterUserRepository;

  public UserServiceImpl(MasterUserRepository masterUserRepository, PasswordEncoder passwordEncoder) {
    this.masterUserRepository = masterUserRepository;
    this.passwordEncoder = passwordEncoder;
  }

  @Override
  public boolean emailExists(String vemail) {
    return masterUserRepository.findByVemail(vemail).isPresent();
  }

  @Override
  public ResponseEntity<ApiResponse> findAll(SearchRequest searchRequest, PaginationRequest paginationRequest) {
    LOGGER.info("Finding users");
    String query = (searchRequest == null || searchRequest.query() == null)
        ? ""
        : searchRequest.query().trim();

    Page<MasterUser> userPage = masterUserRepository.searchUsers(query, buildPageable(paginationRequest));

    if (userPage.isEmpty()) {
      LOGGER.info("No users found");
      return PagingResponseHelper.response(
          HttpStatus.NOT_FOUND,
          "No users found",
          Collections.emptyList());
    }

    List<String> userIds = userPage.getContent()
        .stream()
        .map(MasterUser::getVuserid)
        .toList();

    Map<String, MasterUser> usersMap = masterUserRepository.findAllWithRolesByVuseridIn(userIds)
        .stream()
        .collect(Collectors.toMap(MasterUser::getVuserid, Function.identity()));

    // urutan mengikuti userPage (sudah ter-sort & ter-paginate)
    List<UserDTO> users = userPage.getContent()
        .stream()
        .map(user -> usersMap.get(user.getVuserid()))
        .filter(Objects::nonNull)
        .map(UserDTO::fromObject)
        .toList();

    PaginationResponse<UserDTO> paginationResponse = new PaginationResponse<>(
        users,
        userPage.getTotalPages(),
        userPage.getTotalElements(),
        userPage.getSize(),
        userPage.getNumber(),
        userPage.hasNext());

    LOGGER.info("Users found: {}, page: {}, total pages: {}",
        userPage.getNumberOfElements(), userPage.getNumber(), userPage.getTotalPages());
    return PagingResponseHelper.response(HttpStatus.OK, "Users found", paginationResponse);
  }

  @Override
  public ResponseEntity<ApiResponse> findByEmail(String vemail) {
    LOGGER.info("Finding user by email: {}", vemail);
    Optional<MasterUser> user = masterUserRepository.findByVemail(vemail);
    if (user == null) {
      LOGGER.info("User not found with email: {}", vemail);
      return PagingResponseHelper.response(
          HttpStatus.NOT_FOUND,
          "User not found",
          Collections.emptyList());
    }
    LOGGER.info("User found with email: {}", vemail);
    return PagingResponseHelper.response(
        HttpStatus.OK,
        "User found",
        UserDTO.fromObject(user.get()));
  }

  @Override
  public ResponseEntity<ApiResponse> findByFullname(String vfullname) {
    LOGGER.info("Finding user by fullname: {}", vfullname);
    List<MasterUser> users = masterUserRepository.findByVfullname(vfullname);
    if (users.isEmpty()) {
      LOGGER.info("No users found with fullname: {}", vfullname);
      return PagingResponseHelper.response(
          HttpStatus.NOT_FOUND,
          "No users found",
          Collections.emptyList());
    }
    LOGGER.info("Users found with fullname: {}, count: {}", vfullname, users.size());
    List<UserDTO> userDTOs = users.stream()
        .map(UserDTO::fromObject)
        .toList();
    return PagingResponseHelper.response(
        HttpStatus.OK,
        "Users found",
        userDTOs);
  }

  public ResponseEntity<ApiResponse> findById(String vuserid) {
    LOGGER.info("Finding user by ID: {}", vuserid);
    Optional<MasterUser> user = masterUserRepository.findByIdWithRoles(vuserid);
    if (user == null) {
      LOGGER.info("User not found with ID: {}", vuserid);
      return PagingResponseHelper.response(
          HttpStatus.NOT_FOUND,
          "User not found",
          Collections.emptyList());
    }
    LOGGER.info("User found with ID: {}", vuserid);
    return PagingResponseHelper.response(
        HttpStatus.OK,
        "User found",
        UserDTO.fromObject(user.get()));
  }

  @Override
  public ResponseEntity<ApiResponse> findByRole(String role) {
    LOGGER.info("Finding users by role: {}", role);
    List<MasterUser> users = masterUserRepository.findByRole(role);
    if (users.isEmpty()) {
      LOGGER.info("No users found with role: {}", role);
      return PagingResponseHelper.response(
          HttpStatus.NOT_FOUND,
          "No users found with role: " + role,
          Collections.emptyList());
    }
    LOGGER.info("Users found with role: {}, count: {}", role, users.size());
    List<UserDTO> userDTOs = users.stream()
        .map(UserDTO::fromObject)
        .toList();
    return PagingResponseHelper.response(
        HttpStatus.OK,
        "Users found with role: " + role,
        userDTOs);
  }

  @Override
  public ResponseEntity<ApiResponse> findByUsername(String vusername) {
    LOGGER.info("Finding user by username: {}", vusername);
    Optional<MasterUser> user = masterUserRepository.findByVusername(vusername);
    if (user == null) {
      LOGGER.info("User not found with username: {}", vusername);
      return PagingResponseHelper.response(
          HttpStatus.NOT_FOUND,
          "User not found",
          Collections.emptyList());
    }
    LOGGER.info("User found with username: {}", vusername);
    return PagingResponseHelper.response(
        HttpStatus.OK,
        "User found",
        UserDTO.fromObject(user.get()));
  }

  @Override
  public ResponseEntity<ApiResponse> createData(HttpServletRequest httpServletRequest,
      CreateUserRequest createUserRequest) {
    LOGGER.info("Creating new user with username: {}", createUserRequest.username());
    if (usernameExists(createUserRequest.username())) {
      LOGGER.info("Username already exists: {}", createUserRequest.username());
      return PagingResponseHelper.response(
          HttpStatus.BAD_REQUEST,
          "Username already exists",
          Collections.emptyList());
    }

    if (emailExists(createUserRequest.email())) {
      LOGGER.info("Email already exists: {}", createUserRequest.email());
      return PagingResponseHelper.response(
          HttpStatus.BAD_REQUEST,
          "Email already exists",
          Collections.emptyList());
    }

    LocalDateTime now = LocalDateTime.now(APPLICATION_ZONE);

    MasterUser masterUser = new MasterUser();
    masterUser.setVusername(createUserRequest.username());
    masterUser.setVemail(createUserRequest.email());
    masterUser.setVphonenumber(createUserRequest.phoneNumber());
    masterUser.setVpassword(passwordEncoder.encode(createUserRequest.password()));
    masterUser.setVfullname(createUserRequest.fullname());
    masterUser.setCreatedAt(now);
    masterUser.setCreatedBy(httpServletRequest.getUserPrincipal().getName());

    try {
      masterUserRepository.saveAndFlush(masterUser);
    } catch (Exception e) {
      LOGGER.error("Error occurred while creating user", e);
      return PagingResponseHelper.response(
          HttpStatus.INTERNAL_SERVER_ERROR,
          "Error occurred while creating user",
          Collections.emptyList());
    }

    LOGGER.info("New user created successfully with ID: {}", masterUser.getVuserid());
    return PagingResponseHelper.response(HttpStatus.CREATED, "New user created successfully",
        UserDTO.fromObject(masterUser));
  }

  @Override
  public ResponseEntity<ApiResponse> updateData(HttpServletRequest httpServletRequest,
      UpdateUserRequest updateUserRequest, String vuserid) {
    LOGGER.info("Updating user with ID: {}", vuserid);
    Optional<MasterUser> user = masterUserRepository.findById(vuserid);
    if (user == null) {
      LOGGER.info("User not found with ID: {}", vuserid);
      return PagingResponseHelper.response(
          HttpStatus.NOT_FOUND,
          "User not found",
          Collections.emptyList());
    }

    LocalDateTime now = LocalDateTime.now(APPLICATION_ZONE);

    MasterUser masterUser = user.get();
    masterUser.setVusername(updateUserRequest.username());
    masterUser.setVfullname(updateUserRequest.fullname());
    masterUser.setVemail(updateUserRequest.email());
    masterUser.setVphonenumber(updateUserRequest.phoneNumber());
    masterUser.setUpdatedAt(now);
    masterUser.setUpdatedBy(httpServletRequest.getUserPrincipal().getName());

    try {
      masterUserRepository.saveAndFlush(masterUser);
    } catch (Exception e) {
      LOGGER.error("Error occurred while updating user", e);
      return PagingResponseHelper.response(
          HttpStatus.INTERNAL_SERVER_ERROR,
          "Error occurred while updating user",
          Collections.emptyList());
    }

    LOGGER.info("User updated successfully with ID: {}", masterUser.getVuserid());
    return PagingResponseHelper.response(HttpStatus.OK, "User updated successfully", UserDTO.fromObject(masterUser));
  }

  @Override
  public ResponseEntity<ApiResponse> updatePassword(HttpServletRequest httpServletRequest,
      UpdateUserPasswordRequest updateUserPasswordRequest,
      String vuserid) {
    LOGGER.info("Updating user password with ID: {}", vuserid);
    Optional<MasterUser> user = masterUserRepository.findById(vuserid);
    if (user == null) {
      LOGGER.info("User not found with ID: {}", vuserid);
      return PagingResponseHelper.response(
          HttpStatus.NOT_FOUND,
          "User not found",
          Collections.emptyList());
    }

    if (!passwordEncoder.matches(updateUserPasswordRequest.currentPassword(), user.get().getVpassword())) {
      LOGGER.info("Current password does not match for user ID: {}", vuserid);
      return PagingResponseHelper.response(
          HttpStatus.BAD_REQUEST,
          "Current password does not match",
          Collections.emptyList());
    }

    if (passwordEncoder.matches(updateUserPasswordRequest.newPassword(), user.get().getVpassword())) {
      LOGGER.info("New password cannot be the same as the current password for user ID: {}", vuserid);
      return PagingResponseHelper.response(
          HttpStatus.BAD_REQUEST,
          "New password cannot be the same as the current password",
          Collections.emptyList());
    }

    if (!updateUserPasswordRequest.newPassword().equals(updateUserPasswordRequest.confirmNewPassword())) {
      LOGGER.info("New password and confirm new password do not match for user ID: {}", vuserid);
      return PagingResponseHelper.response(
          HttpStatus.BAD_REQUEST,
          "New password and confirm new password do not match",
          Collections.emptyList());
    }

    LocalDateTime now = LocalDateTime.now(APPLICATION_ZONE);

    MasterUser masterUser = user.get();
    masterUser.setVpassword(passwordEncoder.encode(updateUserPasswordRequest.newPassword()));
    masterUser.setUpdatedAt(now);
    masterUser.setUpdatedBy(httpServletRequest.getUserPrincipal().getName());

    try {
      masterUserRepository.saveAndFlush(masterUser);
    } catch (Exception e) {
      LOGGER.error("Error occurred while updating user password", e);
      return PagingResponseHelper.response(
          HttpStatus.INTERNAL_SERVER_ERROR,
          "Error occurred while updating user password",
          Collections.emptyList());
    }

    LOGGER.info("User password updated successfully with ID: {}", masterUser.getVuserid());
    return PagingResponseHelper.response(HttpStatus.OK, "User password updated successfully",
        UserDTO.fromObject(masterUser));
  }

  @Override
  public ResponseEntity<ApiResponse> deleteData(String vuserid) {
    LOGGER.info("Deleting user with ID: {}", vuserid);
    Optional<MasterUser> user = masterUserRepository.findById(vuserid);
    if (user == null) {
      LOGGER.info("User not found with ID: {}", vuserid);
      return PagingResponseHelper.response(
          HttpStatus.NOT_FOUND,
          "User not found",
          Collections.emptyList());
    }
    try {
      masterUserRepository.delete(user.get());
    } catch (Exception e) {
      LOGGER.error("Error occurred while deleting user", e);
      return PagingResponseHelper.response(
          HttpStatus.INTERNAL_SERVER_ERROR,
          "Error occurred while deleting user",
          Collections.emptyList());
    }
    LOGGER.info("User deleted successfully with ID: {}", vuserid);
    return PagingResponseHelper.response(HttpStatus.OK, "User deleted successfully", Collections.emptyList());
  }

  @Override
  public ResponseEntity<ApiResponse> softDeleteData(HttpServletRequest httpServletRequest, String vuserid) {
    LOGGER.info("Soft deleting user with ID: {}", vuserid);
    Optional<MasterUser> user = masterUserRepository.findById(vuserid);
    if (user == null) {
      LOGGER.info("User not found with ID: {}", vuserid);
      return PagingResponseHelper.response(
          HttpStatus.NOT_FOUND,
          "User not found",
          Collections.emptyList());
    }
    try {
      MasterUser masterUser = user.get();
      masterUser.setDeletedBy(httpServletRequest.getUserPrincipal().getName());
      masterUser.setDeletedAt(LocalDateTime.now(APPLICATION_ZONE));
      masterUserRepository.saveAndFlush(masterUser);
    } catch (Exception e) {
      LOGGER.error("Error occurred while soft deleting user", e);
      return PagingResponseHelper.response(
          HttpStatus.INTERNAL_SERVER_ERROR,
          "Error occurred while soft deleting user",
          Collections.emptyList());
    }
    LOGGER.info("User soft deleted successfully with ID: {}", vuserid);
    return PagingResponseHelper.response(HttpStatus.OK, "User soft deleted successfully", Collections.emptyList());
  }

  @Override
  public boolean usernameExists(String vusername) {
    return masterUserRepository.findByVusername(vusername).isPresent();
  }

  private Pageable buildPageable(PaginationRequest paginationRequest) {
    int page = paginationRequest.page() == null
        ? DEFAULT_PAGE
        : Math.max(paginationRequest.page(), DEFAULT_PAGE);
    int size = paginationRequest.size() == null || paginationRequest.size() <= 0
        ? DEFAULT_SIZE
        : Math.min(paginationRequest.size(), MAX_PAGE_SIZE);

    String sortField = USER_SORT_FIELDS.getOrDefault(
        paginationRequest.sortField() == null ? "username" : paginationRequest.sortField(),
        "vusername");

    Sort.Direction direction = paginationRequest.direction() == null ? Sort.Direction.ASC
        : "desc".equalsIgnoreCase(paginationRequest.direction()) ? Sort.Direction.DESC : Sort.Direction.ASC;

    return PageRequest.of(
        page,
        size,
        Sort.by(direction, sortField));
  }
}
