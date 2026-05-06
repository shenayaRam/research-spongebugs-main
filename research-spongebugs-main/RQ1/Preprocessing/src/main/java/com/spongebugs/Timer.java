package com.sorald;
public class Timer {
    static final int timeouts [] = {1000 , 2000 , 3000 , 3500};

    private static int findMax(int [] array) {
       int max = Integer.MIN_VALUE;
       for (int i = 0; i < array.length; i++) {
           if (array[i] > max) {
              max = array[i];
           }
       }
       return max;
    }

    private static void checkIfContained(double number) {
        for (int i : timeouts) {
            if ((double) i == number) {
                System.out.println("SUCCESS!"); 
                // TODO
            }
        }
    }
    public static void main(String[] args) throws InterruptedException {
        int max = findMax(timeouts);
        double counter = 0.0;
        while (counter < max) {
            Thread.sleep(3500);
            counter += 3.5;
            checkIfContained(counter);
        }
    }

}

