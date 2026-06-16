package com.sorald;
public class C244834{
int sumString(String some) {
    int sum = 0;
    for (int i = 0; i < some.length(); i++)
        sum += (some.charAt(i) >= '0' && some.charAt(i) <= '9') ? (some.charAt(i) - '0') : 0; 
    return sum;
}

}
