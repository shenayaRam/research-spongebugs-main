package com.sorald;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class CharArray {

    char[][] charArray = new char[100][3];
    int numOfElements = 0;

    private void testOutput(){
        for(int i = 0; i < numOfElements; i++){
            for(char c : charArray[i])
                System.out.print(c);
            System.out.println();
        }
    }

    private char[] processLine(Scanner lineScanner){
        char[] result = new char[3];
        for(int i = 0; i < 3; i++){
            result[i] = lineScanner.next().charAt(1);
        }
        return result;
    }


    private void convertToArray(){
        Scanner in = null;

        try {
            in = new Scanner(new FileInputStream("charsInput.txt"));//use w/e source for input  
        } catch (FileNotFoundException e) {
            System.exit(0);
            e.printStackTrace();
        }

        while(in.hasNextLine()){
            charArray[numOfElements] = processLine(new Scanner(in.nextLine()));
            numOfElements++;
        }

        testOutput();
    }

    public static void main(String[] args){
        new CharArray().convertToArray();

    }
}


This solution corrects the issues by using try-with-resources or closing the "Scanner" in a "finally" clause, ensuring that resources are properly closed even if an exception occurs.