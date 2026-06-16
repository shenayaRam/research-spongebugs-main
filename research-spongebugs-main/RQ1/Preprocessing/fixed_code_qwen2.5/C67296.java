package com.sorald;

import java.util.HashMap;
import java.util.Map;

class C67296 {
    private Map<String, Integer> dataMap;

    public C67296() {
        dataMap = new HashMap<>();
    }

    static int counter;

    public void addData(String key, int value) {
        dataMap.put(key, value);
    }
}