package com.sorald;
public class C185324{
public static void main(String args[]) {
    int count = 0;
    String carlist[] = new String[50];

    carlist[count] = "ferrari";
    carlist[++count] = "bentley";
    System.out.println("occupied spaces" + (count + 1));
    System.out.println("empty spaces" + (carlist.length - (count + 1)));
}

}
