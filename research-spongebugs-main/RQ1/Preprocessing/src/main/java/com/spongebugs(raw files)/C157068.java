package com.sorald;
public class C157068{
public static void main(String[] argu) {

    int index=8;
    for(int i=0;i<5;i++) {

        for(int j=index;j>0;j--) {
            System.out.print("-");
        }
        index--;
        if(i==4) {
            System.out.print("*");
        }else {
            System.out.print(" ");
        }   
    }
}

}
