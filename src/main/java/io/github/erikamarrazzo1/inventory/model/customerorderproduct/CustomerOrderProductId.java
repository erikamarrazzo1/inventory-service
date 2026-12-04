package io.github.erikamarrazzo1.inventory.model.customerorderproduct;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@Embeddable
public class CustomerOrderProductId implements Serializable {

    private Long customerOrderId;
    private Long productId;

    public CustomerOrderProductId(Long customerOrderId, Long productId) {
        this.customerOrderId = customerOrderId;
        this.productId = productId;
    }

    public CustomerOrderProductId() {}
}
