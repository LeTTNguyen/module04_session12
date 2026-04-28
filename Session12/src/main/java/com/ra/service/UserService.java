package com.ra.service;

import com.ra.exception.EmailAlreadyExistsException;
import com.ra.exception.InvalidRoleException;
import com.ra.exception.UserNotFoundException;
import com.ra.model.dto.request.UserLoginDto;
import com.ra.model.dto.request.UserRegisterRequest;
import com.ra.model.dto.response.UserResponse;
import com.ra.model.entity.User;
import com.ra.repository.UserRepository;
import com.ra.security.JwtProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final JwtProvider  jwtProvider;
    private final PasswordEncoder passwordEncoder;

    public void register(UserRegisterRequest request) throws EmailAlreadyExistsException {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyExistsException("Email already exists");
        }

        User user = User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .phone(request.getPhone())
                .role("ROLE_USER")
                .build();
        userRepository.save(user);
    }

    public UserResponse login(UserLoginDto request){
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));
        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Passwords don't match");
        }
        String accessToken = jwtProvider.generateToken(user);
        String refreshToken = jwtProvider.generateRefreshToken(user);
        return new UserResponse(accessToken, refreshToken);
    }

    public void changeUserRole(Long id,String role){
        User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found"));
        if (!role.equals("ROLE_ADMIN") &&
                !role.equals("ROLE_STAFF") &&
                !role.equals("ROLE_CUSTOMER")) {
            throw new InvalidRoleException("Invalid role");
        }
        user.setRole(role);
        userRepository.save(user);
    }
    public User getCurrentUser(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        return userRepository.findByEmail(username).orElseThrow(() -> new UserNotFoundException("User not found"));
    }

}
