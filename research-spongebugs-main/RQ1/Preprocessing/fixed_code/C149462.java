package com.sorald;

private C149462(String s){
    // <end issue>
}



public class C149462 {
    // <start issue>
    public static String camelCasedString(String s) {
        boolean shouldCapitalize = true;
        char[] arr = s.toCharArray();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == ' ') {
                shouldCapitalize = true;
            } else if (shouldCapitalize) {
                arr[i] = Character.toUpperCase(arr[i]);
                shouldCapitalize = false;
            } else {
                arr[i] = Character.toLowerCase(arr[i]);
            }
        }
        return new String(arr);
    }

    // <end issue>
}