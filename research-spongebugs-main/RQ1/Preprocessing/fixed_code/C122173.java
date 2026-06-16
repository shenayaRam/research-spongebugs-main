package com.sorald;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class ForTest {
    public static void main(String args[]) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int i = 0;
        System.out.println("Press S to stop.");
        while (!br.readLine().equals("S")) {
            System.out.println("Pass #" + i);
            i++;
        }
    }
}