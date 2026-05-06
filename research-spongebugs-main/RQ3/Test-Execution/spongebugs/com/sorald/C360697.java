package com.sorald;
public class C360697{

    private static final String BEFORE_REMMOVE_SPACE = "Before remmoveSpace:";
    private static final String AFTER_REMMOVE_SPACE = "After remmoveSpace:";

public static void main(String[] args) {

    String testString = " ";
    System.out.println(BEFORE_REMMOVE_SPACE + testString);
    System.out.println(AFTER_REMMOVE_SPACE + removeSpace(testString));

    testString = " StartWithEmpty";
    System.out.println(BEFORE_REMMOVE_SPACE + testString);
    System.out.println(AFTER_REMMOVE_SPACE + removeSpace(testString));

    testString = "There are a few spaces separated by letters ";
    System.out.println(BEFORE_REMMOVE_SPACE + testString);
    System.out.println(AFTER_REMMOVE_SPACE + removeSpace(testString));

    testString = "There  Are2SpacesConsessConsecutively";
    System.out.println(BEFORE_REMMOVE_SPACE + testString);
    System.out.println(AFTER_REMMOVE_SPACE + removeSpace(testString));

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
