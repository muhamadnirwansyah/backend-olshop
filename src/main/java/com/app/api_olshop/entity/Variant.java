package com.app.api_olshop.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "variants")
public class Variant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "sku", nullable = false, unique = true)
    private String sku;
    @Column(name = "size", nullable = false)
    private String size;
    @Column(name = "color")
    private String color;
    @Column(name = "price")
    private BigDecimal price;
    @Column(name = "stock")
    private Integer stock;
    @ManyToOne
    @JoinColumn(name = "item_id")
    private Item item;
    @Version
    private Long version;
}
