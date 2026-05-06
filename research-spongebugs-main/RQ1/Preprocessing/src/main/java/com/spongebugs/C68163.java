package com.sorald;
public class C68163{
public static void main(String[] args) {
    String input="1234.56";
    String str=".";
    float result=0;
    int j=3;//this is used for multiply by 10^j

    for(int i=0;i<input.length();i++){
        if (input.charAt(i)!=str.charAt(0)){
            char m=input.charAt(i);//Convert String to Character
            float x=(float) input.charAt(i);//Getting the ASCI value
            x=x-48;//Now x converted to the real float value
            float y=(float) (x* (Math.pow(10, j)));//Multiplication Operation for conversion
            result=result+y;
            j=j-1;
                        }
        else{
            System.out.println("Welcome to my World");// to make the loop work..You can change it if you want
        }
    }
    System.out.println("Result after the conversion:"+result);
}

}
