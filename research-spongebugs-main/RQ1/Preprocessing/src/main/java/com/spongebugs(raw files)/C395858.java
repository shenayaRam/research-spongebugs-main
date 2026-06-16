package com.sorald;
public class C395858{
public static void main(String[] args) {

    int x= 373;
    int k;
    int n =x;


    for ( k= String.valueOf(x).length()-1;k>0;k--){
        System.out.println(n);
        if (isPrime(n)){
            String m=String.valueOf(n).substring(0, k);
            n=Integer.parseInt(m);
            continue;

        }else {
            break;
        }
    }

    if( k==0){
        System.out.println("Number is Russianl Doll Number "+x);
    }else {
        System.out.println("Number is not Russianl Doll Number "+x);
    }



}

private static  boolean isPrime(int x) {
    boolean check=true;
    for (int i=2;i<x/2;i++){
        if( (x%i)==0){

        check=false;

        }
    }

    return check;
}

}
