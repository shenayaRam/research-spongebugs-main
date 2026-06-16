package com.sorald;
public class C286698{
public static void printGrid(int rows, int cols){
    for (int i = 1; i <=rows; i++){
        boolean isFirst = true;
        for (int j = i; j<=cols*rows; j=j+rows){
            if (isFirst) {
              System.out.print(j);
              isFirst = false;
            }
            else {
               System.out.print(", " + j);
            }
        }
        System.out.println();
    }
}

}
