package com.sorald;
public class C51820{
private static boolean startsWith(String value, String[] chars){
    for(String check:chars){
        if(value.indexOf(check) == 0 || value.indexOf(check.toUpperCase()) == 0){
            return true;
        }
    }
    return false;
} 

}
