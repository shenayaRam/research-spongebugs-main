package com.sorald;
public class C11770{
private static void generateSequence(int num) {
    System.out.println(num);

    if(num == 1) {
        return;
    }

    if(num % 2 == 0) {
        generateSequence(num/2);
    } else {
        generateSequence(num*3+1); // I think it should be in else ;)
    }
}

}
