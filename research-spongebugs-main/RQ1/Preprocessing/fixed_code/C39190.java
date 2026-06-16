package com.sorald;
public class C39190{
    public static void main(String[] commandlineArguments) {
        if (commandlineArguments.length == 0) {
            System.out.println("Please enter a least one commandline!");
        } else {
            Integer number = new Integer(0); // initialize number
            try {
                number = Integer.parseInt(commandlineArguments[0]);
            } catch (NumberFormatException exception) { // NumberFormatException
                System.out.println(exception + " is not a integer!");
                System.exit(1); // end program
            }
        }
        
        String asterisk = asterisks(number); // A (return address)
        System.out.println(asterisk);
    }

    public static String asterisks(Integer number) {
        if (number == 0) {
            return "";
        } else {
            return "*" + asterisks(number - 1);
        }
    }
}