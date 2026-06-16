package com.sorald;
public class C360697{
public static void main(String[] args) {

    String testString = " ";
    System.out.println("Before remmoveSpace:" + testString);
    System.out.println("After remmoveSpace:" + removeSpace(testString));

    testString = " StartWithEmpty";
    System.out.println("Before remmoveSpace:" + testString);
    System.out.println("After remmoveSpace:" + removeSpace(testString));

    testString = "There are a few spaces separated by letters ";
    System.out.println("Before remmoveSpace:" + testString);
    System.out.println("After remmoveSpace:" + removeSpace(testString));

    testString = "There  Are2SpacesConsessConsecutively";
    System.out.println("Before remmoveSpace:" + testString);
    System.out.println("After remmoveSpace:" + removeSpace(testString));

  }

  public static String removeSpace(String s) {

    int firstIndexOfSpace = s.indexOf(" ");
    if (firstIndexOfSpace == -1) {
      return s;
    } else {
      return s.substring(0, firstIndexOfSpace)
          + removeSpace(s.substring(firstIndexOfSpace + 1, s.length()));
    }

  }

}
