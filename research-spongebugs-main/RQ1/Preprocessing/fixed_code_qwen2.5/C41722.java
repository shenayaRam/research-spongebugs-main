package com.sorald;
public class C41722{
    private C41722() { // Error: Private constructor is not allowed.
        throw new UnsupportedOperationException("This constructor is private and should not be called.");
    }

    public static int fib2(int n){
           if(n<=0){return 0;}
           if(n<2){return 1;}
           else{ return fib2(n-1)+fib2(n-2);}
    }
}