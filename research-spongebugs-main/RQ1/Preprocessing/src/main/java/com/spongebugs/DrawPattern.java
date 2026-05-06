package com.sorald;
public class DrawPattern {

        public static void main(String[] args) {
            int i, j;
            int num = 7;
            for (i = 0; i < num; i++) {
                for (j = 0; j < num; j++) {
                    if (isConditionMatch(num, i, j)) {
                        System.out.print("X");
                    } else {
                        System.out.print(" ");
                    }
                }
                System.out.println();
            }

        }

        private static boolean isConditionMatch(int num, int i, int j) {
            return (i != j && (i == (num - 1) / 2 || j == (num - 1) / 2));
        }

    }

