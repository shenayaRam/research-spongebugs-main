package com.sorald;


import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class Classtest2 {

    public static void main(String[] args) throws IOException {

        File f = new File("trombones.txt");
        f.createNewFile();
        Scanner myScanner = new Scanner(System.in);
        boolean numExiste = menu(new Scanner(f), myScanner);
        while (!(numExiste)){
            numExiste = menu(new Scanner(f), myScanner);
        }
        myScanner.close();

    }

    private static boolean menu(Scanner fileScanner, Scanner myScanner) throws FileNotFoundException{
        String word = "";
        System.out.println("What number would you like to check for?");
        String number = myScanner.nextLine().trim();

        while(fileScanner.hasNextLine()){
            word = fileScanner.nextLine();
            if(word.trim().equals(number)){
                System.out.println("The number "+number+ " is there");
                return true;
            }else{
                //Not the number
            }
        }
        System.out.println("The number "+ number+ " is not in the file\n\n");
        return false;

    }
} // main } // class

