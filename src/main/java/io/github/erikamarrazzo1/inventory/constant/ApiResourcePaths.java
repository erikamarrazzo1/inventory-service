package io.github.erikamarrazzo1.inventory.constant;

public interface ApiResourcePaths {

    String BASE_PATH = "/api";
    String BASE_PATH_V1 = BASE_PATH + "/v1";

    String SEARCH = "/search";

    // Customer Orders
    String CUSTOMER_ORDERS_V1 = BASE_PATH_V1 + "/customer-orders";

    // Customer Order Log Errors
    String CUSTOMER_ORDER_LOG_ERRORS_V1 = BASE_PATH_V1 + "/customer-order-log-errors";

    // Products
    String PRODUCTS_V1 = BASE_PATH_V1 + "/products";

    // Product Categories
    String PRODUCT_CATEGORIES_V1 = BASE_PATH_V1 + "/product-categories";

}
