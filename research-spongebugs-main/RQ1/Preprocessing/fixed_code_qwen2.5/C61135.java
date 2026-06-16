package com.sorald;
public class C61135 {
    private String name;

    public C61135(String name) {
        this.name = name;
    }

    public static void compare_letters(String name1, String name2) {
        int equalLetters = 0 ;

        for( char c1 : name1.toCharArray() )
            for( char c2 : name2.toCharArray() )
                if( c1 == c2 ) equalLetters++;

        System.out.println("num of equal letters " + equalLetters);
    }

}