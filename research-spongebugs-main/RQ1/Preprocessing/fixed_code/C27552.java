package com.sorald;

public class C27552 {
// <end issue>

private static int findMin(int arg0, int arg1, int arg2) {
    int low = arg0;
    low = Math.min(low, arg1);
    low = Math.min(low, arg2);

    return low;
}

}