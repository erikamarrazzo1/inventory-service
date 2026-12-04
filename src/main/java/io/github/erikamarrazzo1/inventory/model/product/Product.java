package io.github.erikamarrazzo1.inventory.model.product;

import io.github.erikamarrazzo1.inventory.model.customerorderproduct.CustomerOrderProduct;
import io.github.erikamarrazzo1.inventory.model.productcategory.ProductCategory;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Table(name = "product")
@Getter
@Setter
@ToString(onlyExplicitlyIncluded = true)
public class Product implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @ToString.Include
    private String name;

    @ToString.Include
    private String productNumber;

    @ToString.Include
    private BigDecimal price;

    @ToString.Include
    private Long availableStock;

    private LocalDateTime createDateTime;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "product_category_id")
    private ProductCategory productCategory;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<CustomerOrderProduct> customerOrderProducts;
}
