package com.sorald;


public class EndLoopWithBooleanMethod {
    static boolean[] a = new boolean[1];
    public static void main(String[] args){

        while(a[0] == false){
            EndLoop(a);
            System.out.print(".");
            EndLoop(a);
        }
    }

    public static void EndLoop(boolean[] b){
        b[0] = true;
    }
}

