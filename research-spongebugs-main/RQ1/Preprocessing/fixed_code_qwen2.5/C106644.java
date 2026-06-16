package com.sorald;

public class C106644 {
    public static void main(String[] args) {
        int myfirstinteger = 1;
        int secondinteger = 2; // <start issue>
        int thirdinteger = 0;
        int result = myfirstinteger / thirdinteger; 
        // will still fail, you cannot divide by 0
    }
}