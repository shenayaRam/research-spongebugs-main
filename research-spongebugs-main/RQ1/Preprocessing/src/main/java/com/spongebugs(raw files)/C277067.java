package com.sorald;
public class C277067{
int totalResults = 34;
int itemsperPage = 10;
int i = 0;
int j = 1;
int loopSize = (totalResults / itemsperPage);

public void makeLoop() {
    loopSize = (totalResults % itemsperPage > 0) ? ++loopSize : loopSize;

    for (i = 1; i <= loopSize; i++) {
        System.out.print("nextPage " + i + "...");
        for (; j < i * itemsperPage; j++) {
            if (j > totalResults) {
                break;
            }
            System.out.print(" Filenummer " + (j));
        }
        System.out.println();

    }

}

}
