package com.sorald;
public class C192083{
public int getIndexOfNumber(String s){
    for(int i = 0; i < s.length(); i++){
        int ascii = (int)s.charAt(i);
        if(ascii >= 48 && ascii <= 57)
            return i;
    }
    return -1; //not found
}

}
