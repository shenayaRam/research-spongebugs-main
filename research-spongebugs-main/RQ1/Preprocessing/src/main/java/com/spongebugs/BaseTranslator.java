package com.sorald;
public class BaseTranslator {

    public static int[] convertBase(int[] f, int A, int B, int P)
    {
        if(A < 2) return null;
        if(B < 2) return null;
        if(P < 1) return null;
        if (f==null) return null;

        int[] converted = new int[P];
        int N = f.length;

        for (int i=0; i<N; i++) if (f[i]<0 || f[i]>=A) return null;

        int[] copy = new int[N];

        for (int i=0;i<N;i++) {copy[i]=f[i];}

        int i = 0;

        for (i=0; i<P;i++) {
            int carry=0;

            for(int idx=N-1; idx>=0; idx--) {

                int x = copy[idx]*B + carry;
                int next = x % A;
                carry = x / A;

                copy[idx] = next;
            }

            converted[i]=carry;
        }


        return converted;  
    }
}

