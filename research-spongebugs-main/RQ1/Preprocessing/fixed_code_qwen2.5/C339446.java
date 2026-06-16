package com.sorald;
public class C339446 {
static int[][] columns = { 
                        { 1, 2, 3, 4 },
                        { 1, 2, 3, 4 },
                        { 1, 2, 3, 4 }, 
                        { 1, 2, 3, 4 } 
                        };

public static void run(int columnNumber) {
    columns[columnNumber][0] = 500;
}


This code now adds a private constructor to hide the implicit public one.