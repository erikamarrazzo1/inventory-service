package it.demo.interview.inventory.utils;

import java.util.UUID;

public class UUIDUtils {

    public static String generateID(int length) {
        return UUID.randomUUID().toString().replaceAll("-", "").substring(0, length).toUpperCase();
    }

}
