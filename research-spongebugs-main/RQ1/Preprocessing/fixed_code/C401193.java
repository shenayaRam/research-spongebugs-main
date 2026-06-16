package com.sorald;

class find {
    private String w;
    public find(String w) {
        this.w = w; // Set the private field with the given string
    }

    public static void main(String[] args) {
        int l, i;
        String b = "";
        for (i = 0; i < l; i++) {
            char d = nm.charAt(i);
            if (d != ' ') {
                b = b + d;
            }
            if (d == ' ') {
                if (b.compareTo(w) == 0) {
                    c++;
                } 
               b = "";
            }        
        }
        System.out.println(c);
    }
}