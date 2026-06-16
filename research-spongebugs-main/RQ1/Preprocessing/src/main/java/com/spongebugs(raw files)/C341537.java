package com.sorald;
public class C341537{
public static int getValue(char character){
    return character;//<-- unicode value is being returned, e.g. char 0 -> int 48
    // char ranges from 0 - 65535
}

}
