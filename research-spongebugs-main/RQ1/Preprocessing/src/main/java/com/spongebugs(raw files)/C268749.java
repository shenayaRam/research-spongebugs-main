package com.sorald;
public class C268749{
public char toLowercase(char c) {
    int offset = 'a' - 'A';
    if (c >= 'A' && c <= 'Z') {
        return (char) (c + offset);
    }
    return c;
}

public char toUppercase(char c) {
    int offset = 'a' - 'A';
    if (c >= 'a' && c <= 'z') {
        return (char) (c - offset);
    }
    return c;
}

}
