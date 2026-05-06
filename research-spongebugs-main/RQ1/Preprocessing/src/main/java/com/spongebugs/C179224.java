package com.sorald;
public class C179224{
public static boolean compareLast4(String one, String two){

    if(one.length() != two.length() || one.length() < 4) return false;

    one = one.substring(one.length()-4);
    two = two.substring(two.length()-4);

    return one.equals(two);
}

}
