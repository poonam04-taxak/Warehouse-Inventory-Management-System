package com.Warehouse.demo.Entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity //Without it: Hibernate ignores the class.
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
public class Product {
    @Id //Marks the primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "sku", nullable = false, unique = true, length = 50)
   private String sku;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "description", length = 500)
    private String description;

    @Column(name = "price", nullable = false, precision = 10, scale = 2) //DECIMAL(10,2)
    private BigDecimal price;

    @Column(name = "barcode_path")
    private String barcodePath;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL,
    orphanRemoval = true)
            private List<InventoryItem> inventoryItems = new ArrayList<>();

    int createdAt;
    int updatedAt;
}
