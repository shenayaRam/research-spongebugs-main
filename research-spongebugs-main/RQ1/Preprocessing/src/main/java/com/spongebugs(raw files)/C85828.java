package com.sorald;
public class C85828{
public static void main(String args[]) {
    recursiveMethod(2222224);
}

public static void recursiveMethod(int x){
    if(x > 0){
        if (x % 2 == 0){
            System.out.println("True");
        }
        else{
            System.out.println("False");
        }
        recursiveMethod(x - 1);
    }
}

}
