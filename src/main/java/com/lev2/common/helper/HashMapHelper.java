package com.lev2.common.helper;

import java.util.HashMap;

public class HashMapHelper {
    public static HashMap<String , Object> stringToHashMap(String queryString){
        HashMap<String , Object> map = new HashMap<>();
        if (queryString == null || queryString.isBlank()) {
            return map;
        }

        // Remove ? if it exists
        if (queryString.startsWith("?")) {
            queryString = queryString.substring(1);
        }

        for (String pair : queryString.split("&")) {

            String[] parts = pair.split("=", 2);

            String key = parts[0];
            String value = parts.length > 1 ? parts[1] : "";

            map.put(key, value);
        }

        return map;
    }
}
