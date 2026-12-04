package io.github.erikamarrazzo1.inventory.exception;

public class ProductStockNotAvailableException extends RuntimeException {

    public ProductStockNotAvailableException(String message) {
        super(message);
    }

}
