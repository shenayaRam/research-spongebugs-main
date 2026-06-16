package com.sorald;
import java.util.Scanner;
import java.util.Stack;


public class test5 {

private int numRows;
private int numCols;

public test5(){
 Scanner input = new Scanner(System.in);
 System.out.println("Enter number of rows: ");
 numRows = input.nextInt();
 System.out.println("Enter number of cols: ");
 numCols = input.nextInt();

 Stack<Point>stack = new Stack<Point>();
 stack.push(new Point(0,0));


 while(!stack.isEmpty()){

     if(currentPath(stack.pop(),stack)){
         System.out.println("Maze is solvable");
     }



 }

}

public static void main(String[]args){

    new test5();

}

private boolean currentPath(Point point, Stack<Point>stack){
    int currentRow = point.getRow();
    int currentCol = point.getCol();

    while(currentRow!=numRows-1 || currentCol!=numCols-1){
        boolean canGoRight = canGoRight(currentRow,currentCol);
        boolean canGoUp = canGoUp(currentRow,currentCol);
        boolean canGoDown = canGoDown(currentRow,currentCol);

        if(canGoRight){
            if(canGoUp){
                stack.push(new Point(currentRow-1,currentCol));
            }
            if(canGoDown){
                stack.push(new Point(currentRow+1,currentCol));
            }
            currentCol = currentCol+1;
        }
        else{
            if(canGoUp){
                if(canGoDown){
                    stack.push(new Point(currentRow+1,currentCol));

                }
                currentRow = currentRow-1;

            }
            else if(canGoDown){
                currentRow = currentRow+1;
            }
            else{
                return false;
            }

        }
    }

    return true;
}



private  boolean canGoUp(int row, int col){
    return row-1>=0; 
}

private  boolean canGoRight(int row, int col){
    return col+1<numCols;
}

private  boolean canGoDown(int row, int col){
    return row+1<numRows;
}

class Point{
    private int row;
    private int col;

    public Point(int row, int col){
        this.row = row;
        this.col = col;
    }

    public int getRow(){
        return row;
    }

    public int getCol(){
        return col;
    }
}
}

