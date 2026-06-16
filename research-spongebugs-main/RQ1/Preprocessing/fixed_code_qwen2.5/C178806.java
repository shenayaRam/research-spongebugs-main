package com.sorald;

public class C178806 {
    private int size;

    public C178806(int size) {
        this.size = size;
    }

    public static void printCross(int size, char display) {
        if( size <= 0 ) {
            return;
        }

        for( int row = 0; row < size; row++ ) {
            for( int col = 0; col < size; col++ ) {
                if( col == row || col == size - row - 1) {
                    System.out.print(display);
                }
                else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}


package com.sorald;

public class C178806 {
    private int size;
    private char display;

    public C178806(int size, char display) {
        this.size = size;
        this.display = display;
    }

    public static void printCross(int size, char display) {
        if( size <= 0 ) {
            return;
        }

        for( int row = 0; row < size; row++ ) {
            for( int col = 0; col < size; col++ ) {
                if( col == row || col == size - row - 1) {
                    System.out.print(display);
                }
                else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}