package io.github.erikamarrazzo1.inventory.event.message;

import lombok.*;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class CustomerOrderEventMessage {
    private String orderNumber;
}
