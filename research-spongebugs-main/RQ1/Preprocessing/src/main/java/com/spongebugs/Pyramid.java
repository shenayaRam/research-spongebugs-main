package com.sorald;
public class Pyramid {
    public static void main(String[] args) {
        int mid = 1;        

        for (int i = 0; i <= 4; i++) {

            // left spaces
            for (int x = 4; x > i; x--) {
                System.out.print(" ");
            }

            // left digits
            for (int z = 1; z <= i; z++) {
                System.out.print(z);
            }

            // middle digit
            System.out.print(mid);
            mid++;

            // right digits
            for(int b = i; b > 0; b--){
                System.out.print(b);
            }

            // right spaces
            for (int y = 4; y > i; y--) {
                System.out.print(" ");
            }

            System.out.println();
        }
    }
}

