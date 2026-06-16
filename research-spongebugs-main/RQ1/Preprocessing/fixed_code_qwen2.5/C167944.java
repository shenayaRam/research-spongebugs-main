package com.sorald;

public class C167944{
    // No need to initialize super() in this case.
    public C167944(){
        // Do nothing
    }
    
    // <end issue>
    public static String removeMultipleCharsFromStr(String str,char temp) {
        StringBuffer sb = new StringBuffer();
        for(int i=0;i<str.length();i++) {
            sb.append(str.charAt(i));
        }       
        for(int i=0;i<sb.length();i++) {
            if(Character.toLowerCase(sb.charAt(i)) == Character.toLowerCase(temp)) {
                sb.deleteCharAt(i);
                i--;      
            }
        }       
        System.out.println("Final string: " +sb.toString());
        return sb.toString();
    }

}