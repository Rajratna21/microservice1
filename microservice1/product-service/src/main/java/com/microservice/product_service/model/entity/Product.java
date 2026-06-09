package com.microservice.product_service.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "PRODUCTS")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(name = "NAME",nullable = false)
    private String name;

    @Column(name="DESCRIPTION",length = 2000)
    private String description;

    @Column(name = "PRICE",nullable = false,precision = 10,scale = 2)
    private BigDecimal price;

    @Column(name = "SALE_PRICE",nullable = false,precision = 10,scale = 2)
    private BigDecimal salePrice;

    @Column(name = "SKU",nullable = false)
    private String sku;

    @Column(name="SELLER_ID")
    private String sellerId;

    @Column(name="RATING")
    private double rating;

    @Column(name="REVIEW_COUNT")
    private int reviewCount;

    @CreationTimestamp
    @Column(name = "CREATION_TIME",updatable = false)
    private LocalDateTime creationTime;

    @UpdateTimestamp
    @Column(name="UPDATION_TIME")
    private LocalDateTime updationTime;

    public enum ProductStatus{
        ACTIVE,INACTIVE,OUT_OF_STOCK,DELETED
    }

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS")
    private ProductStatus status;


}
