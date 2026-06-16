package com.sorald;

import java.util.HashMap;

class C214004 {
    private C214004() {}

    public static boolean checkStatus(int a) {
        if (a == 10)
            return true;
       return false;
   }

   public static void main(String[] args) {
       HashMap<String, Integer> map = new HashMap<>();
       map.put("Key1", 1);
       map.put("Key2", 2);

       System.out.println(checkStatus(map.get("Key1"))); // <end issue>
   }
}