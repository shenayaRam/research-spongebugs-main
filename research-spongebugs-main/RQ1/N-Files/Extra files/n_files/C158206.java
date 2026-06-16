package com.sorald;
public class C158206{
public static void display(int[] input) {
    String out = "Numbers ";
    int first = input[0];
    int last = -1;
    int older = first;
    for (int i : input) {
        if (i == older + 1) {
            last = i;
            older++;
        } else if (i > older + 1) {
            out += last > first ? first + " through " + last + ", " : first + ", ";
            first = i;
            older = i;
        }
        if (i == input[input.length - 1]) {
            out += last > first ? first + " through " + last : first;
        }
    }
    System.out.println(out);
}

}
