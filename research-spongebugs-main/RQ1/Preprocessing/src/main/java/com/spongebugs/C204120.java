package com.sorald;
public class C204120{
public boolean isBinary(String number){
    char[] ary = number.toCharArray();
    for(char c : ary) {
        if(!(c == '0' || c == '1')) return false;
    }
    return true;
}

}
