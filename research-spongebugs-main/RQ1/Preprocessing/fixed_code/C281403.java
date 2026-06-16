package com.sorald;

public class C281403 {
    // <end issue>
    static void printArray(int[][] array) {
        //get number of digits
        int count = array.length * array[0].length;
        //get power of function
        int power;

        //probably the only time I'd ever end a for loop in a semicolon
        //this gives us the number of digits we need
        //You could also use logs I guess but I'm not a math guy
        for(power = 0; count / Math.pow(10, power) > 1; power++);

        for(int i = 0; i < array.length; i++){
            System.out.print("{");
            for(int j = 0; j < array[0].length; j++){
               //Let's say Power is 0. That means we have a single-digit number, so we need
               // +1 for the single digit. I throw in 2 to make it extra wide
               System.out.print(String.format("%" + Integer.toString(power + 2) 
                   + "s", Integer.toString(array[i][j])));
           }
            System.out.println("}");
     }
}