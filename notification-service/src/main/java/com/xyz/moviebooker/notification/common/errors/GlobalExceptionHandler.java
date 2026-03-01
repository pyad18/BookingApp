package com.xyz.moviebooker.notification.common.errors;

import com.xyz.moviebooker.shared.ApiError; import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.*; import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*; import java.time.Instant;
@RestControllerAdvice
public class GlobalExceptionHandler {
  @ExceptionHandler(NotFoundException.class) public ResponseEntity<ApiError> nf(NotFoundException ex, HttpServletRequest req) {
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiError("NOT_FOUND", ex.getMessage(), Instant.now(), req.getRequestURI()));
  }
  @ExceptionHandler(ConflictException.class) public ResponseEntity<ApiError> cf(ConflictException ex, HttpServletRequest req) {
    return ResponseEntity.status(HttpStatus.CONFLICT).body(new ApiError("CONFLICT", ex.getMessage(), Instant.now(), req.getRequestURI()));
  }
  @ExceptionHandler(BadRequestException.class) public ResponseEntity<ApiError> br(BadRequestException ex, HttpServletRequest req) {
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiError("BAD_REQUEST", ex.getMessage(), Instant.now(), req.getRequestURI()));
  }
  @ExceptionHandler(MethodArgumentNotValidException.class) public ResponseEntity<ApiError> ve(MethodArgumentNotValidException ex, HttpServletRequest req) {
    var msg = ex.getBindingResult().getFieldErrors().stream().map(fe->fe.getField()+": "+fe.getDefaultMessage()).findFirst().orElse("Validation error");
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiError("VALIDATION_ERROR", msg, Instant.now(), req.getRequestURI()));
  }
  @ExceptionHandler(Exception.class) public ResponseEntity<ApiError> ie(Exception ex, HttpServletRequest req) {
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiError("INTERNAL_ERROR", ex.getMessage(), Instant.now(), req.getRequestURI()));
  }
}
