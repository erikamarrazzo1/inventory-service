package it.demo.interview.inventory.utils;

import java.util.UUID;

public class UUIDUtils {

    public static String generateOrderNumber() {
        return UUID.randomUUID().toString().replaceAll("-", "").substring(0, 12).toUpperCase();
    }

}
