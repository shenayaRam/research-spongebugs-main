package com.sorald;
public class RecursiveSearch{

    int rowCount = 0;
    int columnCount = 0;
    boolean result = false;

    public boolean searchTable(int[][] data, int element){

        if(data[rowCount].length==columnCount)
        {
            rowCount++;
            columnCount=0;
        }

        if(data.length > rowCount)
        {
            if(data[rowCount][columnCount] == element)
            {
                result = true;
            }
            else
            {
                columnCount++;
                searchTable(data, element);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[][] table = new int[][] { {5, 2, 8, 5, 61}, {3, 9, 6}, {10, 42, 53, 45}};
        System.out.println(new RecursiveSearch().searchTable(table, 45));
    }
}

