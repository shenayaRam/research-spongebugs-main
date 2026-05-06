package com.sorald;
public class TestCustomEquilibriumIndex {
    int equilibrium(int arr[], int n) 
    {
        int i, j;
        int leftsum =0, rightsum=0;

        /* Check for indexes one by one until an equilibrium
           index is found */
        for (i = 0; i < n; ++i) 
        {

            leftsum += arr[i];
            rightsum=0;

            /* get right sum */
            for (j = i + 2; j < n; j++)
                rightsum += arr[j];

            /* if leftsum and rightsum are same, then we are done */
            if (leftsum == rightsum)
                return i+1;
        }

        if(leftsum==0){
            return n-1;
        }

        /* return -1 if no equilibrium index is found */
        return -1;
    }

    public static void main(String[] args) 
    {
        TestCustomEquilibriumIndex equi = new TestCustomEquilibriumIndex();
        int arr[] = {-7, 1, 5, 2, -4, 3, 0};
        int arr_size = arr.length;
        System.out.println(equi.equilibrium(arr, arr_size));
    }
}

