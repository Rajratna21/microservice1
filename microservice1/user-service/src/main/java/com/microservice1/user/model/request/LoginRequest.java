package com.microservice1.user.model.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data

public class LoginRequest {

    @NotBlank
    @Email
    private String email;
    @NotBlank
    @Email
    private String password;

}
