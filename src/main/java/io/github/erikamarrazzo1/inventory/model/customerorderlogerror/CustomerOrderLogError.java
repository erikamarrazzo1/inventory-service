package io.github.erikamarrazzo1.inventory.model.customerorderlogerror;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;
import java.time.LocalDateTime;

@Getter
@Setter
@ToString(onlyExplicitlyIncluded = true)
@Entity
@Table(name = "customer_order_log_error")
public class CustomerOrderLogError implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @ToString.Include
    @Column(nullable = false, unique = true)
    private String orderNumber;

    @ToString.Include
    private LocalDateTime dateTime;

    @ToString.Include
    private String errors;
}
