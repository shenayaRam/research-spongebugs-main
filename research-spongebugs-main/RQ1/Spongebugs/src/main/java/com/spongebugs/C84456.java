package com.sorald;
public class C84456{
public String printString(char [][] grid ){  
     StringBuilder str = new StringBuilder("");

        for(int i=0;i<9;i++){
            for (int j=0;j<9;j++){    
                str.append(String.valueOf(grid[i][j]));
            }
            str.append("\n");
        } 
        return str.toString();
}

}
