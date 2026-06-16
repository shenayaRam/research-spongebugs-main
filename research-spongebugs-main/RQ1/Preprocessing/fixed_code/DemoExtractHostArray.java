package com.sorald;

import java.util.Arrays;
import java.util.Collections;

public class DemoExtractHostArray {
    public static void createHostArray(String[] root, String[] result, int index) {

        StringBuilder host = new StringBuilder();

        // Use a StringBuilder instead. (CODE_SMELL, minor)
        for (; index < root.length-1; i++) {           
            host.append(root[i] + ".");
        }

        if (i < root.length) {
            host.append(root[i]);
        }

        result[index] = host.toString();
        createHostArray(root, result, ++index);
    }

    public static void main(String[] args) throws java.lang.Exception
    {
        String host = "a.b.c.d.e.f";

        String [] tokens = host.split("\\.");

        String [] result = new String[tokens.length];

      createHostArray(tokens, result, 0);

      for (String s : result) {
        System.out.println(s);
      }
    }
}