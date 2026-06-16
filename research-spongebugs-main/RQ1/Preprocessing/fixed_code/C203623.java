package com.sorald;

// <start issue>
public class C203623{
// <end issue>

static void codieren(String s){
    int ZÃ¤hler = 0;
    char[] a = s.toUpperCase().toCharArray();
    for (int i = 0; i<s.length()-2; i++){
        if (a[i] == a[i+1] && a[i] == a[i+2]){
            ZÃ¤hler = 3;
            while ((i+ZÃ¤hler) < s.length() && a[i] == a[i+ZÃ¤hler]) {
                ZÃ¤hler++;
            }
            i = i + ZÃ¤hler - 1;
        }
        System.out.print(a[i]);
        if (ZÃ¤hler != 0) {
            System.out.print(String.valueOf(ZÃ¤hler));
        }
    }
}

// <end issue>
}