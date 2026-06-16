package com.sorald;

import java.util.ArrayList;

public class Util {
    // Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
    private Util() {
        // Do nothing, only intended to be used internally.
    }

    /** Return a list of all the indexes of the 'key' string that occur in the 
     * 'arbitrary' string. If there are none an empty list is returned.
     * 
     * @param key
     * @param arbitrary
     * @return
     */
    public static ArrayList<Integer> allIndexesOf(String key, String arbitrary) {
        ArrayList<Integer> result = new ArrayList<Integer>();
        if (key == null || key.length() == 0 || arbitrary == null || arbitrary.length()<key.length()) {
            return result;
        }

        int loc = -1;
        while ((loc = arbitrary.indexOf(key, loc+1)) > -1) {
            result.add(loc);
        }
        return result;
    }
}