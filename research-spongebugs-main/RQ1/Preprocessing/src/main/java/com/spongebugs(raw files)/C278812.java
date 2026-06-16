package com.sorald;
public class C278812{
static void degitir(String s){
    try{
        java.lang.reflect.Field field = String.class.getDeclaredField("value");  
        field.setAccessible(true);  

        char[] value = (char[])field.get(s);
        value[0] = 'J';  
        value[1] = 'a';  
        value[2] = 'v';  
        value[3] = 'a';  
        value[4] = '!'; 

    }catch(Exception e){
        // Add message.
    }

}

public static void main(String[] args){

    String X = "ahmet";
    System.out.println("X = " + X);
    degitir(X);
    System.out.println("X = " + X);
}

}
