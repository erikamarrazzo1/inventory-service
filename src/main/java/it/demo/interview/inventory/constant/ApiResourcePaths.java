package it.demo.interview.inventory.constant;

public interface ApiResourcePaths {

    String BASE_PATH = "/api";
    String BASE_PATH_V1 = BASE_PATH + "/v1";

    String SEARCH = "/search";

    // Orders
    String CUSTOMER_ORDERS = BASE_PATH_V1 + "/customer-orders";

    // Customer Order Products
    String CUSTOMER_ORDERS_PRODUCTS = BASE_PATH_V1 + "/customer-orders-products";

    // Products
    String PRODUCTS = BASE_PATH_V1 + "/products";

    // Product Categories
    String PRODUCT_CATEGORIES = BASE_PATH_V1 + "/product-categories";
}
