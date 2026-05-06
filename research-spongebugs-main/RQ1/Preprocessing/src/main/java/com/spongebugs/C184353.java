package com.sorald;
public class C184353{
public static String charCount(String [] a){
    for (int i = 0; i < a.length; i++) {
        for (int j = 0; j < a[i].length(); j++) {
            char ch = a[i].charAt(j);
            int charcout = a[i].length();
            return Character.toString(ch)+""+Integer.toString(charcout)+" ";
        }
    } 
    return null;
} 

}
