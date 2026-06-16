package com.sorald;
import java.util.Scanner;

public class C223888 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();
        
        double value = Double.parseDouble(input); // <end issue>
        
        System.out.println("The entered string is: " + value);
    }
}




package com.sorald;
import java.util.Scanner;

public class C223888 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();
        
        double value = Double.parseDouble(input); // <end issue>
        
        System.out.println("The entered string is: " + value);
    }
}