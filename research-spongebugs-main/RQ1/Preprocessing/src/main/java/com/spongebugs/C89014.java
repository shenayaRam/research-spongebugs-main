package com.sorald;
public class C89014{
public void countChars(String str) {
    int numOfChars = 'z' - 'a' + 1;
    int[] arr = new int[numOfChars];
    for (int i = 0; i < str.length(); i++) {
        arr[str.charAt(i) - 'a']++;
    }
    System.out.println("There are " + arr['z' - 'a'] + " z's in here ");
}

}
