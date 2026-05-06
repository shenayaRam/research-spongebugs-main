package com.sorald;
public class C339180{
private static void printSequenz(int n) {


    printSequenz(1,n, true);

}

private static void printSequenz(int current, int total, boolean goingUp) {
    if(!goingUp && current<1){
        return;
    }

    printMany(current);
    if(current+1>total){
        goingUp=false;

    }
    if(goingUp){
        printSequenz(current+1,total,goingUp);
    } else {
        printSequenz(current-1,total,goingUp);
    }


}


private static void printMany(int n) {
    for (int i = 1; i <= n; i++) {
        System.out.print(i);
    }
    System.out.println();
}

public static void main(String[] args) {
    printSequenz(5);
}

}
