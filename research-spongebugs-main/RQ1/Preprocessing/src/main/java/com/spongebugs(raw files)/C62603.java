package com.sorald;
public class C62603{
public char change(char x)
{
    switch (x) {
        case 'a':
            return 'b';
        case 'b':
            return 'a';
        case 't':
            return 'r';
        case 'r':
            return 't';
        default:
            return 'z';
    }
}

}
