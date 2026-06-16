package com.sorald;

public class C291046 {
    // <end issue>

    /**
     * Split String using substring, you'll have to tell where to split
     * @param src String to split
     * @param len where to split
     * @return 
     */
    public static String[] split(String src, int len) {
        if (len == 0 || len > src.length())
            return null;
        
        String[] result = new String[(int)Math.ceil((double)src.length()/(double)len)];
        for (int i=0; i<result.length; i++)
            result[i] = src.substring(i * len, Math.min(src.length(), (i+1)*len));
        return result;
    }
}