package com.sorald;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class StockAnalysis {

    public static void main(String[] args) {


        try {
            Scanner input = new Scanner(new File("values.txt"));

            int i = 0;

            while (input.hasNext()) {

                System.out.println(i +":" +input.nextDouble());
                i++;
                System.out.println(i +":" +input.nextDouble());
                i++;

            }
            input.close();





        } catch (IOException e) {
            System.out.println("Unable to open or read from file.");
        }
    }
}

