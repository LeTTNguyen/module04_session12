package com.ra.controller;

import com.ra.exception.EmailAlreadyExistsException;
import com.ra.model.dto.request.ChangeRoleRequest;
import com.ra.model.dto.request.UserLoginDto;
import com.ra.model.dto.request.UserRegisterRequest;
import com.ra.model.dto.response.ApiResponse;
import com.ra.model.dto.response.UserResponse;
import com.ra.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody UserRegisterRequest userRegisterRequest) throws EmailAlreadyExistsException {
        userService.register(userRegisterRequest);
        return ResponseEntity.ok("Register success");
    }
    @PostMapping("/login")
    public ResponseEntity<UserResponse> login (@RequestBody UserLoginDto  userLoginDto) {
        return ResponseEntity.ok(userService.login(userLoginDto));
    }
    @PutMapping("/{id}/role")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> changeRole(@PathVariable Long id, @Valid @RequestBody ChangeRoleRequest changeRoleRequest) {
        userService.changeUserRole(id,changeRoleRequest.getRole());
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success(null,"Changed role successfully",HttpStatus.OK.value()));
    }
    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUser() {
        return ResponseEntity.ok(userService.getCurrentUser());
    }
}
