package com.sorald;
public class C35046{
public static void main(String[] args) {

    int rows = 25;
    int cols = 25;

    boolean[][] mines = new boolean[rows][cols];

    while(mineCount(mines) < 97){
        dropMine(mines);
    }

    for(int i=0;i<rows;i++){
        for(int j=0;j<cols;j++){
            System.out.print("[");
            if (mines[i][j]){
                System.out.print("*");
            }else{
                System.out.print(" ");
            }
            System.out.print("] ");
        }
        System.out.println();
    }


}

private static void dropMine(boolean[][] mines) {
    int x = (int)(Math.random()*25);
    int y = (int)(Math.random()*25);
    mines[x][y] = true;
}

private static int mineCount(boolean[][] mines) {
    int count = 0;
    for(int i=0;i<25;i++){
        for(int j=0;j<25;j++){
            if (mines[i][j]){
                count++;
            }
        }
    }
    return count;
}

}
