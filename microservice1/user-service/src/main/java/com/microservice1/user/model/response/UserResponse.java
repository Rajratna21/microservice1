package com.microservice1.user.model.response;


import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class UserResponse {
    private String id;
    private String email;
    private String phone;
    private String firstName;
    private String lastName;
    private String address;
    private String city;
    private  String state;
    private  String country;
    private String pinCode;
    private String role;
    private LocalDateTime creationTime;

}
