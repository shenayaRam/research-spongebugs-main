package com.sorald;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class Number {
    public static void main(String[] args) {
        try {

            Map<String, String> mMap = new HashMap<>();
            mMap.put("PostgreSQL", "Free Open Source Enterprise Database");
            mMap.put("DB2", "Enterprise Database , It's expensive");

            Map<String, String> resultMap = new HashMap<>();
            for (String key : resultMap.keySet()) {
                resultMap.put(key, resultMap.getOrDefault(key, ""));
            }
            resultMap.put("Oracle", "Enterprise Database , It's free now ! (hope)");

            System.out.println("One day Oracle.. : " + resultMap.get("Oracle"));

        } catch (Exception e) {
            System.out.println(e.toString());
        }
    }
}