package com.sorald;
 import java.util.Scanner;
 import java.util.LinkedList;
 import java.util.Comparator;

 public class SortedGolfScoresIB {

     public static void main(String[] args) {
         //local variables
         final int SIZE = 10;
         LinkedList<Integer> scores;
         // get the scores
         scores = getScores(SIZE);
         // sore the scores in ascending order
         insertionSort(scores);
         //display the results in ascending order
         displayScores(scores);
    }

    // the getScoresmodule prompts the user for
    // golf scores to populare the scores array.
    public static LinkedList<Integer> getScores(int size) {
        LinkedList<Integer> result = new LinkedList<Integer>();
        // get the scores
        for (int index = 0; index < size; index++) {
            System.out.println("Enter golf score number " + (index + 1) + ":");
            Scanner keyboard = new Scanner(System.in);
            result.add(keyboard.nextInt());
        }
        return result;
    }
    public static void insertionSort(LinkedList<Integer> array) {
         //local variables
         java.util.Collections.sort(array, new Comparator<Integer>() {

            @Override
            public int compare(Integer o1, Integer o2) {
                return o1 - o2;
            }

        });
    }

    public static void displayScores(LinkedList<Integer> scores) {
        //display the scores
        System.out.println("here are the scores: ");
        for (Integer score: scores) {
            System.out.println(score);
        }
    }
}

