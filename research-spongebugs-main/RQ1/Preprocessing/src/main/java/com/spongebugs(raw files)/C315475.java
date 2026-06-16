package com.sorald;
public class C315475{
int doSomething(String... arguments) {
    int sum = 0;
    for (int i = 0; i < arguments.length; i++) {
        sum += Integer.parseInt(arguments[i]);
    }
    return sum;
}

}
