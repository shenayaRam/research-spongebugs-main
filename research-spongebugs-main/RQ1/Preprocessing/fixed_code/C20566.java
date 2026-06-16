package com.sorald;

public class C20566 {
    private C20566() { }
    
    // <end issue>

    public static char[] reverse(char[] args) {
        char[] r = new char[args.length];
        int i,j;
        for(i=args.length-1,j=0; i>=0 && j<args.length; i--, j++) {
            r[j]= args[i]; 
        }
        System.out.println(r);
        return r;
    }
}