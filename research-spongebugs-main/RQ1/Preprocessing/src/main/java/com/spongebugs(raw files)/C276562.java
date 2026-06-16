package com.sorald;
public class C276562{
int totalResults = 34;
int itemsperPage = 10;
int i = 0;
int j = 0;

public void makeLoop() {

    for (i = 1; i <= (totalResults / itemsperPage); i++) {
        System.out.println("nextPage " + i);
        for (; j < i * itemsperPage; j++) {
            if (j > totalResults) {
                break;
            }
            System.out.println("Filenummer " + (j + 1));
        }
    }

}

}
