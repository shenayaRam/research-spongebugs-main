package com.sorald;
public class C278481{
public static void main(String args[]) {
    int row = 15, column = 15, k = 10;
    int my2dArray1[][] = new int[row][column];//5 rows and 5 columns
    //Initializing the array elements to zero

    for (int i = 0; i < row; i++) {
        for (int j = 0; j < column; j++) {
            my2dArray1[i][j] = k;
            k++;
        }
    }
    for (int i = 0; i < row; i++) {
        for (int j = 0; j < column; j++) {
            System.out.print("(" + (i + 1) + " , " + (j + 1) + ")" + " = " + " " + my2dArray1[i][j] + "\t");
        }
        System.out.println();//FÃ¶r att bÃ¶rja en ny rad
    }
    System.out.println("\nThe elements of the matrix are:");
    System.out.println();
    for (int i = 0; i < row; i++) {
        for (int j = 0; j < column; j++) {
            System.out.print((my2dArray1[i][j] + "\t"));
        }
        System.out.println();
    }
    System.out.println("\nTranspose of the matrix is:");
    System.out.println();
    for (int i = 0; i < row; i++) {
        for (int j = 0; j < column; j++) {
            System.out.print((my2dArray1[j][i] + "\t"));
        }
        System.out.println();
    }

    System.out.println();
    System.out.println();

    for (int i = 0; i < row; i++) {
        for (int j = 0; j < column; j++) {
            if (j > i) {//When column is greater than row (Printing on the digagonal and below it only.)
                continue;//Stop printing at this row and go to the next row
            }
            //System.out.print("(" + (i + 1) + " , " + (j + 1) + ")" + " = " + " " + my2dArray1[i][j] + "\t");
            System.out.print(my2dArray1[i][j] + "\t");
        }
        System.out.println();//FÃ¶r att bÃ¶rja nya rad.
    }
    System.out.println();
    System.out.println();

    for (int i = 0; i < row; i++) {
        for (int j = 0; j < column; j++) {
            if (j >= i) {  //Priniting on the diagonal and above it only.                  
                System.out.print(my2dArray1[i][j] + "\t");
            }
        }
        System.out.println();//FÃ¶r att bÃ¶rja nya rad.
        for (int x = 0; x <= i; x++) {
            System.out.print("\t");
        }
    }
    System.out.println();
    System.out.println();

    for (int i = 0; i < row; i++) {
        for (int j = 0; j < column; j++) {
            System.out.print((i == j) ? my2dArray1[i][j] : "\t");
        }
        System.out.println();//FÃ¶r att bÃ¶rja nya rad.  
    }
    System.out.println();
    System.out.println();

    for (int i = 0; i < row; i++) {
        int tab = 0;
        for (int j = 0; j < column; j++) {
            //setting the tab with each pass of the external loop
            //i.e, when we move to the next row. The while loop does the trick
            while (tab != (column - (i + 1))) {
                System.out.print("\t");
                tab++;
            }
            if (j == (column - (i + 1))) {
                System.out.print(my2dArray1[i][j]);
                System.out.println();//FÃ¶r att bÃ¶rja nya rad.  
            }
        }
    }
    System.out.println();
    System.out.println();
    for (int i = 0; i < row; i++) {
        for (int j = 0; j < column; j++) {
            //Left diagonal : i=j
            //right diagonal : sum of (row index + column index) = total number of rows -1 (We subtract 1 becuase array starts from zero)
            System.out.print(((i == j) || (i + j) == (row - 1)) ? my2dArray1[i][j] : " ");
        }
        System.out.println();
    }
    System.out.println();
    System.out.println();
    for (int i = 0; i < row; i++) {
        for (int j = 0; j < column; j++) {
            if ((i + j) <= (row - 1)) {
                System.out.print(my2dArray1[i][j] + "\t");
            }
        }
        System.out.println();
    }
    System.out.println();
    System.out.println();

    for (int i = 0; i < row; i++) {
        for (int j = 0; j < column; j++) {
            if ((i + j) >= (row - 1)) {
                System.out.print(my2dArray1[i][j] + "\t");
            } else {
                System.out.print("\t");
            }
        }
        System.out.println();
    }
    System.out.println();
    System.out.println();
    for (int i = 0; i < row; i++) {
        for (int j = 0; j <= i; j++) {
            if (((i + j) > row - 1)) {
                continue;
            }
            System.out.print(my2dArray1[i][j] + "\t");
            if (i == j) {
                continue;
            }
        }
        System.out.println();
    }
    System.out.println();
    System.out.println();
    for (int i = 0; i < row; i++) {
        for (int j = 0; j < column; j++) {
            if (((i + j) >= row - 1)) {
                System.out.print((i <= j) ? (my2dArray1[i][j] + "\t") : "\t");
            } else {
                System.out.print("\t");
            }
        }
        System.out.println();
    }
    System.out.println();
    System.out.println();
    for (int i = 0; i < row; i++) {
        for (int j = 0; j < column; j++) {
            if (i <= j) {
                System.out.print(((i + j) > (row - 1)) ? "\t" : (my2dArray1[i][j] + "\t"));
            } else {
                System.out.print("\t");
            }
        }
        System.out.println();
    }
    System.out.println();
    System.out.println();
    for (int i = 0; i < row; i++) {
        for (int j = 0; j < column; j++) {
            if ((i + j) >= (row - 1)) {
                System.out.print((i >= j) ? (my2dArray1[i][j] + "\t") : "\t");
            } else {
                System.out.print("\t");
            }
        }
        System.out.println();
    }
    System.out.println();
    System.out.println();
    for (int i = 0; i < row; i++) {
        for (int j = 0; j < column; j++) {
            if (i == (row / 2)) {
                System.out.print(my2dArray1[i][j] + "\t");
            } else {
                System.out.print((j == (column / 2)) ? (my2dArray1[i][j] + "\t") : "\t");
            }
        }
        System.out.println();
        System.out.println();
    }
    System.out.println();
    System.out.println();
}//method main ends here.

}
