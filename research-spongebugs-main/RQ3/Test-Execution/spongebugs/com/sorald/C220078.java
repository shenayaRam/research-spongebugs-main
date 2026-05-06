package com.sorald;
public class C220078{
public int compare(String s1, String s2) {

    if (s1.equals(s2)) return 0;
    else {
        for (int i = 0; i < Math.min(s1.length(), s2.length()); i++) {
            if (s1.charAt(i) > s2.charAt(i)) return 1;
            else return -1;
        }
    }
    return -2;
}

}
