package io.github.erikamarrazzo1.inventory.model.customerorder;

import io.github.erikamarrazzo1.inventory.model.customerorderproduct.CustomerOrderProduct;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@ToString(onlyExplicitlyIncluded = true)
@Entity
@Table(name = "customer_order")
public class CustomerOrder implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @ToString.Include
    @Column(nullable = false, unique = true)
    private String orderNumber;

    @ToString.Include
    private LocalDateTime createDateTime;

    private LocalDateTime lastModifiedDateTime;

    @ToString.Include
    private Long totalProductsQuantity;

    @ToString.Include
    private BigDecimal totalAmount;

    @ToString.Include
    @Enumerated(EnumType.STRING)
    private CustomerOrderStatus status;

    @OneToMany(mappedBy = "customerOrder", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<CustomerOrderProduct> customerOrderProducts;

}
