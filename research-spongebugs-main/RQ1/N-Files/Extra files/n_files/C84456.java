package com.sorald;
public class C84456{
public String printString(char [][] grid ){  
     String str = "";

        for(int i=0;i<9;i++){
            for (int j=0;j<9;j++){    
                str += String.valueOf(grid[i][j]);
            }
            str += "\n";
        } 
        return str;
}

}
