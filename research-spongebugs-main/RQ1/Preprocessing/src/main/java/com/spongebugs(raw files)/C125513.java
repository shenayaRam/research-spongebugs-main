package com.sorald;
public class C125513{
public static void main(String[] args) {
    String str = "Hello";
    System.out.println(alphabeticalOrder(str.toLowerCase()));

}
public static boolean alphabeticalOrder(String str){
    for(int i = 0;i<str.length()-1;i++)         
        if(str.charAt(i) > str.charAt(i+1))
            return false; 
    return true;
}

}
