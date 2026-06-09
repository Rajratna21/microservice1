package com.microservice1.user.service;

import com.microservice1.user.exception.DuplicateEmailException;
import com.microservice1.user.exception.UserDoesNotExistsException;
import com.microservice1.user.model.entity.User;
import com.microservice1.user.model.request.LoginRequest;
import com.microservice1.user.model.request.RegisterRequest;
import com.microservice1.user.model.response.LoginResponse;
import com.microservice1.user.model.response.UserResponse;
import com.microservice1.user.repository.UserRepository;
import com.microservice1.user.security.CustomUserDetailsService;
import com.microservice1.user.security.JwtService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class LoginService {

    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;
    private final CustomUserDetailsService userDetailsService;
    private final JwtService jwtService;

    @Transactional
    public LoginResponse registerUser(RegisterRequest request)
    {
        if(userRepo.existsByEmail(request.getEmail())){
            throw  new DuplicateEmailException("Email already exists!");
        }
        User user =User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .phone(request.getPhone())
                .role(User.Role.ROLE_CUSTOMER).build();
        userRepo.save(user);

        UserDetails userDetails=userDetailsService.loadUserByUsername(user.getEmail());
        String accessToken=jwtService.generateToken(Map.of("role",user.getRole(),"userId",user.getId()),userDetails);
        String refreshToken=jwtService.generateRefreshToken(userDetails);

        return LoginResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .expiresIn(360000L)
                .user(toUserResponse(user))
                .build();

    }
    public UserResponse toUserResponse(User user)
    {
        return  UserResponse.builder()
                .id(user.getId())
                .email(user.getEmail())
                .phone(user.getPhone())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .creationTime(user.getCreationTime())
                .build();
    }

    public LoginResponse loginUser(LoginRequest request)
    {
        //authentication remaining

       User user=userRepo.findByEmail(request.getEmail()).orElseThrow(()-> new UsernameNotFoundException("User does not exists."));

        UserDetails userDetails=userDetailsService.loadUserByUsername(request.getEmail());
        String accessToken=jwtService.generateToken(Map.of("role",user.getRole(),"userId",user.getId()),userDetails);
        String refreshToken=jwtService.generateRefreshToken(userDetails);

        return LoginResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .expiresIn(3600000L)
                .user(toUserResponse(user))
                .build();


    }
}

