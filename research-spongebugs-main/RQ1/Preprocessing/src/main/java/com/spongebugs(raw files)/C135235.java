package com.sorald;
public class C135235{
private int getInt(String s) {
    return s.contains("(") ? 
        -1 * Integer.parseInt(s.replaceAll("[(),]","")) : 
            Integer.parseInt(s.replaceAll("[,]",""));
}  

}
