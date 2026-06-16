package com.sorald;
public class C172675{
// <end issue>
public static void createMatrix(int no) {
    int front = 1, last = no, position = 0;
    for (int i = 0; i < no; i++) {
        for (int j = front; j > 0; j--) {
            System.out.print(j);
        }
        for (int j = 2; j <= last; j++) {
            System.out.print(j);
        }
        position++;
    }
}


Explanation:
- The code has a variable `position` that is not used anywhere.
- It should be removed to ensure the variable is not accessed or modified after its scope.