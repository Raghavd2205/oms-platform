package com.oms.auth_service.auth.service;

import com.oms.auth_service.auth.dto.LoginRequest;
import com.oms.auth_service.auth.dto.LoginResponse;
import com.oms.auth_service.auth.dto.RegisterRequest;
import com.oms.auth_service.auth.dto.RegisterResponse;
import com.oms.auth_service.common.exception.auth.EmailAlreadyExistsException;
import com.oms.auth_service.common.exception.auth.InvalidCredentialsException;
import com.oms.auth_service.user.entity.User;
import com.oms.auth_service.user.enums.Role;
import com.oms.auth_service.user.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.oms.auth_service.security.JwtService;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }
    @Transactional
    public RegisterResponse registerUser(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyExistsException(request.getEmail());
        }

        User user = User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .phoneNumber(request.getPhoneNumber())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.USER)
                .build();

        User user1 = userRepository.save(user);

        return RegisterResponse.builder()
                .id(user1.getId())
                .build();
    }
    public LoginResponse loginUser(LoginRequest request){
        if(!userRepository.existsByEmail(request.getEmail())){
            throw new InvalidCredentialsException();
        }
        User user = userRepository.findByEmail(request.getEmail()).orElseThrow(() ->
                new UsernameNotFoundException("User not found"));
        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {

            throw new InvalidCredentialsException();
        }
        String token = jwtService.generateToken(user);
        return LoginResponse.builder()
                .accessToken(token)
                .build();
    }
}
