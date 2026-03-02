package com.TP.product.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "products")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Product name is required")
    private String name;

    private String description;

    @NotNull @Positive
    private BigDecimal price;

    @NotNull @PositiveOrZero
    private Integer stock;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
}