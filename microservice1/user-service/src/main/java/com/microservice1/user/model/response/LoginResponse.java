package com.microservice1.user.model.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoginResponse {

    private String accessToken;
    private String refreshToken;
    private String tokenType= "Bearer";
    private long expiresIn;
    private UserResponse user;

}
