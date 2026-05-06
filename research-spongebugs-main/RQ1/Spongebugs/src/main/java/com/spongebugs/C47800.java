package com.sorald;
public class C47800{

    private static final String AUTUMN = "Autumn";
    private static final String SUMMER = "Summer";
    private static final String SPRING = "Spring";

public static void main(String[] args) {
  java.util.Date[] testDates = new java.util.Date[] {
      new java.util.Date(114, 11, 20),
      new java.util.Date(114, 11, 21),
      new java.util.Date(114, 2, 20),
      new java.util.Date(114, 2, 21),
      new java.util.Date(114, 5, 20),
      new java.util.Date(114, 5, 21),
      new java.util.Date(114, 8, 20),
      new java.util.Date(114, 8, 21) };
  for (java.util.Date d : testDates) {
    System.out.print(d);
    System.out.print(" ");
    System.out.println(getSeasonName(d));
  }
}

private static String getSeasonName(
    java.util.Date date) {
  java.util.Calendar c = java.util.Calendar
      .getInstance();
  c.setTime(date);
  switch (c.get(java.util.Calendar.MONTH)) {
  case java.util.Calendar.MARCH:
    if (c.get(java.util.Calendar.DAY_OF_MONTH) > 20) {
      return SPRING;
    }
    return "Winter";
  case java.util.Calendar.APRIL:
  case java.util.Calendar.MAY:
    return SPRING;
  case java.util.Calendar.JUNE:
    if (c.get(java.util.Calendar.DAY_OF_MONTH) > 20) {
      return SUMMER;
    }
    return SPRING;
  case java.util.Calendar.JULY:
  case java.util.Calendar.AUGUST:
    return SUMMER;
  case java.util.Calendar.SEPTEMBER:
    if (c.get(java.util.Calendar.DAY_OF_MONTH) > 20) {
      return AUTUMN;
    }
    return SUMMER;
  case java.util.Calendar.OCTOBER:
  case java.util.Calendar.NOVEMBER:
    return AUTUMN;
  case java.util.Calendar.DECEMBER:
    if (c.get(java.util.Calendar.DAY_OF_MONTH) < 21) {
      return AUTUMN;
    }
  }
  return "Winter";
}

}
