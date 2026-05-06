package com.sorald;
public class C52522{
public static boolean containsDuplicate(String str, int number) {
    return str.indexOf(number) != str.lastIndexOf(number);
}

}
