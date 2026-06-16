package com.sorald;
public class C2826{
public int indexOf(char[] hex, char value){
    for(int i=0; i< hex.length; i++){
       if(hex[i] == value){
         return i;
       }
    }
    return -1;
}

}
