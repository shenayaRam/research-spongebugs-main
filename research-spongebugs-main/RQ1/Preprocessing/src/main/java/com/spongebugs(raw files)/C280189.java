package com.sorald;
public class C280189{
public double convert(String s){
    s = s.replace(",",".").replaceAll("\\.(?=.*\\.)","");
    return Double.parseDouble(s);
}

}
