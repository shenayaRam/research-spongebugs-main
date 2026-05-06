package com.sorald;
public class C262449{
public static int vc(String s){
    if(s.length() - 1 < 0) return 0;
    return ((("aeiou".indexOf((s.charAt(s.length()-1)+"").toLowerCase()) >= 0 ? 1 : 0))  
    + vc((s = s.substring(0,s.length()-1))));
}

}
