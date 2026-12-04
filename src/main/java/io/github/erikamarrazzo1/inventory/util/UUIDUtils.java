package io.github.erikamarrazzo1.inventory.util;

import java.util.UUID;

public class UUIDUtils {

    public static String generateID(int length) {
        return UUID.randomUUID().toString().replaceAll("-", "").substring(0, length).toUpperCase();
    }

}
