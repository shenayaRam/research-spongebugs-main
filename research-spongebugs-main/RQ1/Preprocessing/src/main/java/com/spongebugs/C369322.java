package com.sorald;
public class C369322{
public static void main(String[] args) {
        try {

            int div = Integer.parseInt(args[0]);

            int result = 1/div;

            System.out.println(result);

        }catch (ArithmeticException e) {
            System.out.println("Trying to divide by 0 is not ok.");
        } catch (RuntimeException e) {
            System.out.println("Runtime Exception");
        } 
        finally {
            System.out.println("The program will now exit");
        }
    }

}
