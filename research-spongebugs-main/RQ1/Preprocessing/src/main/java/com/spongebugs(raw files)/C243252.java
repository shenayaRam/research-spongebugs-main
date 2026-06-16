package com.sorald;
public class C243252{
public static int compareDates(String d1, String d2) {
        String[] split1 = d1.split(":");
        String[] split2 = d2.split(":");

        int n1 = Integer.parseInt(split1[0]);
        int n2 = Integer.parseInt(split2[0]);

        if (n1 != n2)
            return Integer.compare(n1,n2);
        return Integer.compare(Integer.parseInt(split1[1]),Integer.parseInt(split2[1]));
    }

}
