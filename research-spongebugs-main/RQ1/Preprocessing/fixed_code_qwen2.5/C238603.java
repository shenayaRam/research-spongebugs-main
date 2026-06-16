package com.sorald;

public class C238603 {
    // <end issue>

static int[][] permute(int[] initial, int[] min, int[] max, int step) {
    int dim = initial.length;                     //assume all arrays are equal, should probably check though
    int[] start = new int[dim];                   //array for storing the starting value of each loop
    for (int i = 0; i < dim; i++) {
        start[i] = min[i]+(initial[i]-min[i])%step;//finds the smallest value within the given bounds
    }
    int[] steps = new int[dim];                   //number of iterations of each loop
    int totalElements=1;                          //total elments in result
    for (int i = 0; i < dim; i++) {
        steps[i] = (max[i]-start[i])/step+1;      //computes the number of steps in each dimension on [min,max] inclusive
        totalElements*=steps[i];
    }

    int[][] results = new int[totalElements][];//for storing results
    for (int i = 0; i < totalElements; i++) {
        results[i]= new int[dim];
        int temp = i;
        for (int j = 0; j < dim; j++) {
            results[i][j] = start[j] + ((temp%steps[j]) * step);//clever method for looping through the array sand storing the result
            temp/=steps[j];
        }
    }
    return results;
}