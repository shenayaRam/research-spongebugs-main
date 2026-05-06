package com.sorald;
public class C289936{
public static String addPounds(String s, int x){
    StringBuilder a = new StringBuilder("");

    //starting from 1 so i can do mod division easily
    for(int i = 1; i <= s.length(); i++){

        //check if next # has to be placed at the end
        if(i + 1 > s.length() && (i + 1) % x == 0){
            a.append("#");

        //check if next # has to be placed somewhere inside the string
        }else if(i % x == 0){
            a.append(s.charAt(i - 1));
            a.append("#");

        //oherwise just add the char at i-1
        }else {
            a.append(s.charAt(i - 1 ));

        }
    }
    return a.toString();
}

}
