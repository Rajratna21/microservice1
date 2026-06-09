package com.microservice.product_service.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "CATEGORIES")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(name = "NAME",unique = true,nullable = false)
    private String name;

    @Column(name = "DESCRIPTION")
    private  String description;
    @Column(name = "IMAGE_URL")
    private String imageUrl;


}
