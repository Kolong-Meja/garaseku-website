package com.faisalrmdhn.GaraseKu.service.impl;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.faisalrmdhn.GaraseKu.model.dto.payloads.PaginationRequest;
import com.faisalrmdhn.GaraseKu.model.dto.payloads.SearchRequest;
import com.faisalrmdhn.GaraseKu.model.dto.payloads.users.UpdateUserPasswordRequest;
import com.faisalrmdhn.GaraseKu.model.dto.payloads.users.UpdateUserRequest;
import com.faisalrmdhn.GaraseKu.model.dto.responses.ApiResponse;
import com.faisalrmdhn.GaraseKu.model.entity.MasterUser;
import com.faisalrmdhn.GaraseKu.repository.MasterUserRepository;
import com.faisalrmdhn.GaraseKu.service.UserService;
import com.faisalrmdhn.GaraseKu.util.PagingResponseHelper;

import jakarta.servlet.http.HttpServletRequest;

@Service
public class UserServiceImpl implements UserService {

  private static final Logger LOGGER = LoggerFactory.getLogger(UserServiceImpl.class);
  private static final ZoneId APPLICATION_ZONE = ZoneId.of("Asia/Jakarta");
  private static final DateTimeFormatter RESPONSE_TIMESTAMP_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
  private final PasswordEncoder passwordEncoder;

  private static final int DEFAULT_PAGE = 0;
  private static final int DEFAULT_SIZE = 10;
  private static final int MAX_PAGE_SIZE = 100;

  private final MasterUserRepository masterUserRepository;

  public UserServiceImpl(MasterUserRepository masterUserRepository, PasswordEncoder passwordEncoder) {
    this.masterUserRepository = masterUserRepository;
    this.passwordEncoder = passwordEncoder;
  }

  @Override
  public ResponseEntity<ApiResponse> deleteAllSettings(String vuserid) {
    // TODO Auto-generated method stub
    return null;
  }

  @Override
  public ResponseEntity<ApiResponse> deleteData(String vuserid) {
    // TODO Auto-generated method stub
    return null;
  }

  @Override
  public ResponseEntity<ApiResponse> deleteSetting(String vuserid, String vsettingkey) {
    // TODO Auto-generated method stub
    return null;
  }

  @Override
  public boolean emailExists(String vemail) {
    // TODO Auto-generated method stub
    return false;
  }

  @Override
  public ResponseEntity<ApiResponse> findAll(SearchRequest searchRequest, PaginationRequest paginationRequest) {
    // TODO Auto-generated method stub
    return null;
  }

  @Override
  public ResponseEntity<ApiResponse> findByEmail(String vemail) {
    // TODO Auto-generated method stub
    return null;
  }

  @Override
  public ResponseEntity<ApiResponse> findByFullname(String vfullname) {
    // TODO Auto-generated method stub
    return null;
  }

  @Override
  public ResponseEntity<ApiResponse> findById(String vuserid) {
    // TODO Auto-generated method stub
    return null;
  }

  @Override
  public ResponseEntity<ApiResponse> findByRole(String role) {
    // TODO Auto-generated method stub
    return null;
  }

  @Override
  public ResponseEntity<ApiResponse> findByUsername(String vusername) {
    // TODO Auto-generated method stub
    return null;
  }

  @Override
  public ResponseEntity<ApiResponse> findSetting(String vuserid, String vsettingkey) {
    // TODO Auto-generated method stub
    return null;
  }

  @Override
  public ResponseEntity<ApiResponse> findSettingsByUserId(String vuserid) {
    // TODO Auto-generated method stub
    return null;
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
    return PagingResponseHelper.response(HttpStatus.OK, "User updated successfully", masterUser);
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
    return PagingResponseHelper.response(HttpStatus.OK, "User password updated successfully", masterUser);
  }

  @Override
  public ResponseEntity<ApiResponse> upsertSetting(String vuserid, String vsettingkey, String vsettingvalue) {
    // TODO Auto-generated method stub
    return null;
  }

  @Override
  public boolean usernameExists(String vusername) {
    // TODO Auto-generated method stub
    return false;
  }

}
