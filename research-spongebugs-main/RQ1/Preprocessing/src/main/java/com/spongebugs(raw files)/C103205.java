package com.sorald;
public class C103205{
public boolean find7(int num) {
    // check if it's a multiple of 7:
    if (num % 7 == 0) {
        return true;
    }

    // if it's not, check if it contains the character 7:
    return String.valueOf(num).contains("7");
}

}
