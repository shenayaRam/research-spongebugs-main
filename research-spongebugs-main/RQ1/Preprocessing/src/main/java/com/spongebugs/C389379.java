package com.sorald;
public class C389379{
private void printHorizontalLine() {
    for (int i = 0; i <= 9; i++) {
        System.out.print((i % 3 == 0) ? "+" : "-");
    }
}

private void printCells() {
    for (int i = 0; i <= 9; i++) {
        System.out.print((i % 3 == 0) ? "|" : " ");
    }
}

void MakingShapes() {
    for (int j = 0; j <= 3; j++) {
        this.printHorizontalLine();
        System.out.println();
        this.printCells();
        System.out.println();
    }
    this.printHorizontalLine();
}

}
