package com.sorald;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class ForTest {
    public static void main(String args[]) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int i;
        System.out.println("Press S to stop.");
        for(i = 0; !br.readLine().equals("S"); i++)
            System.out.println("Pass #" + i);
    }
}

