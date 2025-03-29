package it.demo.interview.inventory.exception;

public class ProductStockNotAvailableException extends RuntimeException {

    public ProductStockNotAvailableException(String message) {
        super(message);
    }

}
