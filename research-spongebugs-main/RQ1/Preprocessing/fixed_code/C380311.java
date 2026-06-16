package com.sorald;
public class C380311{

private C380311() {
    // Private constructor
}

public static void printScores(double[][] trajectories, int ROWS, int COLS, int[] MPH){
   System.out.println("                    Projectile Distance (feet)");
   System.out.println("   MPH      25 deg      30 deg      35 deg      35 deg      40 deg          45 deg");
   System.out.println("=============================================================================="); 


   for(int row = 0; row < ROWS; row++){
       System.out.printf("%5d", MPH[row]);
       for(int col = 0; col < COLS; col++){
          System.out.printf("%13.2f", trajectories[row][col]);
       }
       System.out.println();
   }  
}