package com.sorald;

import java.util.*;

public class C164913 {
    private int last_answer = 0; // <start issue>
    public static void countToTen(int last_answer) { // <end issue>

        last_answer++;

        if (last_answer < 10) {
            return countToTen(last_answer);
        } else {
            return last_answer;
        }
    }

    public static void main(String[] args) {
        System.out.println(countToTen(5)); // Expected output: 6
    }
}