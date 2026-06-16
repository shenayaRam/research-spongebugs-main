package com.sorald;
public class C14989{
public static void switchThem (java.util.List<Integer> al, 
                               java.util.List<Integer> bl) 
{
    java.util.List<Integer> t = new java.util.ArrayList<Integer>(al);
    al.clear();
    al.addAll(bl);
    bl.clear();
    bl.addAll(t);
}

public static void main(String[] args) {
    Integer[] first = { 1, 2, 3, 4, 5 };
    Integer[] second = { 6, 7, 8 };
    System.out.println("First: " + java.util.Arrays.toString(first));
    System.out.println("Second: " + java.util.Arrays.toString(second));
    java.util.List<Integer> fList = new java.util.ArrayList<Integer>();
    fList.addAll(java.util.Arrays.asList(first));
    java.util.List<Integer> sList = new java.util.ArrayList<Integer>();
    sList.addAll(java.util.Arrays.asList(second));

    switchThem(fList, sList);
    first = fList.toArray(new Integer[fList.size()]);
    second = sList.toArray(new Integer[sList.size()]);
    System.out.println("First: " + java.util.Arrays.toString(first));
    System.out.println("Second: " + java.util.Arrays.toString(second));
}

}
