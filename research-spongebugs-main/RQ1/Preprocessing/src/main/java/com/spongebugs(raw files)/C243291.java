package com.sorald;
import java.util.Scanner;

class DigPro {
static int[] arr = new int[10]; // eskan ban@  chem imanum inchi a statik,
int prod = 1;
public static void main(String[] args){
Scanner in = new Scanner(System.in);
DigPro obj = new DigPro();
obj.prime(in.nextInt());

}



public void prime(int n){
for (int i = 1; i < 10; ++i){
   for (int j = 0; j < 9; ++j) {
       if (n % i == 0) {

           arr[j] = i;

       }
   prod =  prod * arr[j];
   }

}
System.out.print(prod);
}

}

