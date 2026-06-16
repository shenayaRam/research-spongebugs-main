package com.sorald;
public class C255427{
String splitIfLong(String s){
    if(s.length() < 11) return s + " ";
    else{
        String result = "";
        String temp = "";
        for(int i = 0; i < s.length(); i++){
            temp += s.charAt(i);
            if(i == 9)
                temp += " ";
                result += temp;
                temp = "";
        }
        return result + " ";
    }
}

}
