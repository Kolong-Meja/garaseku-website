package com.faisalrmdhn.GaraseKu.util;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.faisalrmdhn.GaraseKu.model.dto.responses.ApiResponse;

public final class PagingResponseHelper {
  private static final ZoneId APPLICATION_ZONE = ZoneId.of("Asia/Jakarta");
  private static final DateTimeFormatter RESPONSE_TIMESTAMP_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

  public static final ResponseEntity<ApiResponse> response(HttpStatus status, String message, Object resource) {
    ApiResponse body = new ApiResponse(
        status.value(),
        status.is2xxSuccessful(),
        message,
        LocalDateTime.now(APPLICATION_ZONE).format(RESPONSE_TIMESTAMP_FORMAT),
        resource);
    return ResponseEntity.status(status).body(body);
  }
}
