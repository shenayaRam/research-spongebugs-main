package com.sorald;

import java.util.*;

public class C239863 {
    private static void makeAtt(double min, double max, double sz, int depth, double[] vals) {
        //Guard against bad depth
        if (depth < 0) return;
        if (depth == 0) {
            System.out.print("{"); 
            for(double d : vals){
                System.out.print(d + " ");
            }
            System.out.print("}\n\n");
        }
        else{
            for(double i = min; i < max; i += sz){
                double[] newVals = new double[vals.length + 1];
                for(int z = 0; z < vals.length; z++) newVals[z] = vals[z];
                newVals[vals.length] = i;
                makeAtt(min, max, sz, depth - 1, newVals);
            }
        }
    }

    public static void main(String[] args) {
        // Example usage
        double min = 0.5;
        double max = 2.5;
        double sz = 0.2;
        int depth = 3;
        double[] vals = {1.0, 2.0, 3.0, 4.0};
        
        makeAtt(min, max, sz, depth, vals);
    }
}