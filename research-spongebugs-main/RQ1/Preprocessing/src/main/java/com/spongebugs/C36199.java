package com.sorald;
public class C36199{
public int calculateSomething(int a) {
    if (a == 0) {
        return 1;
    } else {
        return a * calculateSomething(a - 1);
    }
}

}
