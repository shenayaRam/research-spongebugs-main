package com.sorald;
public class C361206{
int toInt(String number) {
    int num = 0;
    for (int i=0; i<number.length(); i++) {
        num = num*10 + (number.charAt(i)-'0');
    }
    return num;
}

}
