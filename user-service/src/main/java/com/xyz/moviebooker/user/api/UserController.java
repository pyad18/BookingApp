package com.xyz.moviebooker.user.api;

import com.xyz.moviebooker.shared.UserDto;
import com.xyz.moviebooker.user.repo.UserRepository;
import com.xyz.moviebooker.user.common.errors.NotFoundException;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api") @Tag(name="User Service")
public class UserController {
  private final UserRepository repo;
  public UserController(UserRepository repo){this.repo=repo;}
  @GetMapping("/b2c/me") @PreAuthorize("hasRole('USER')")
  public UserDto me(org.springframework.security.core.Authentication auth) {
    var u = repo.findById(auth.getName()).orElseThrow(() -> new NotFoundException("User not found"));
    return new UserDto(u.getUserId(), u.getEmail(), u.getPhone());
  }
  @GetMapping("/internal/users/{userId}") @PreAuthorize("hasRole('INTERNAL')")
  public UserDto internal(@PathVariable String userId) {
    var u = repo.findById(userId).orElseThrow(() -> new NotFoundException("User not found: "+userId));
    return new UserDto(u.getUserId(), u.getEmail(), u.getPhone());
  }
}
