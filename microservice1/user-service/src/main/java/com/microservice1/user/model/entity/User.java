package com.microservice1.user.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "USERS")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    @Column(nullable = false,unique = true,name = "EMAIL")
    private String email;
    @Column(nullable = false,name = "PASSWORD")
    private String password;
    @Column(nullable = false,name = "FIRSTNAME")
    private String firstName;
    @Column(nullable = false,name = "LASTNAME")
    private String lastName;
    @Column(name = "PHONE")
    private String phone;
    @Column(nullable = false,name = "ADDRESS")
    private String address;
    @Column(nullable = false,name = "CITY")
    private String city;
    @Column(nullable = false,name = "STATE")
    private String state;
    @Column(nullable = false,name = "PIN_CODE")
    private String pinCode;
    @Column(nullable = false,name = "COUNTRY")
    private String country;
    @Column(name = "IS_DEFAULT")
    private  boolean isDefault;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false,name = "ROLE")
    private Role role;
    @Column(nullable = false,name = "IS_ENABLED")
    private boolean enabled=true;
    @Column(name = "IS_ACC_NON_LOCKED")
    private boolean accountNonLocked=true;
    @CreationTimestamp
    @Column(name = "CREATION_TIME")
    private LocalDateTime creationTime;
    @UpdateTimestamp
    @Column(name = "MOD_TIME")
    private LocalDateTime modifiedTIme;
    public  enum Role
    {
        ROLE_CUSTOMER,ROLE_ADMIN,ROLE_SELLER
    }


}
