package com.sorald;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class NumberPrinter {
  public static void main(String[] args) throws FileNotFoundException{
    File f = new File("text.txt");
    try (Scanner scanner = new Scanner(f)) {
      while(scanner.hasNextLine()) {
        System.out.println(scanner.nextLine());
      }
      if (scanner.hasNextLine()) {
        scanner.nextLine();
      }
    }
  }
}