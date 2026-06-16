package com.sorald;
import java.util.Scanner;

/**
 * @author Waseem
 */
public class Sear {
    public static void main(String[] args) {
        int index[] = {12, 13, 14, 15, 16};
        boolean flag = false;

        Scanner a = new Scanner(System.in);
        System.out.println("enter the number");
        int b = a.nextInt();

        for (int i : index) {
            if (flag = b == i) {
                break;
            } else {
                System.out.println(i);  // No need for this,but,even then this is fine!
            }
        }  // to close for-loop

        if (flag) {
            System.out.println("Number Found");
        } else {
            System.out.println("Number not Found!!!");
        }
    }  // to close main() method
}  /// to close class Sear

