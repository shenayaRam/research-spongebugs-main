package com.sorald;
private C360802() {}

public class C360802{
    public static int percent90OrMore( int [] temp ) {
        int count = 0;
        for ( int i = 0; i < temp.length; i++ ) {
            if ( temp[i] >= 90 ) {
                count++;
            }
        }

        return count;
    }
}