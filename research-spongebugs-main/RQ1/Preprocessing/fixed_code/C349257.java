import java.util.*;
import org.apache.commons.lang3.StringUtils;

package com.sorald;
public class C349257 {
    public static void main(String[] args) {
        // Remove this "String" constructor (CODE_SMELL, major)
        String s = new StringBuilder("Test").toString();
        System.out.println(s);
    }
}