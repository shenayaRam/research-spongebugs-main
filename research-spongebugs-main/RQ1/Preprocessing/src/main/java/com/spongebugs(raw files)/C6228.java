package com.sorald;
public class C6228{
public boolean palindrome (int n) {
    return String.valueOf(n).equals(new StringBuilder(String.valueOf(n)).reverse().toString());
}

}
