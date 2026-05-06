package com.sorald;
public class C68068{
private static final java.text.SimpleDateFormat sdf = 
  new java.text.SimpleDateFormat("yyyyMMdd");
public static String calculateCorrectDate(
    java.util.Date d) {
  java.util.Calendar cal = java.util.Calendar
      .getInstance();
  cal.setTime(d);
  int dayOfWeek = cal
      .get(java.util.Calendar.DAY_OF_WEEK);
  if (dayOfWeek >= java.util.Calendar.MONDAY
      && dayOfWeek < java.util.Calendar.THURSDAY) {
    cal.set(java.util.Calendar.DAY_OF_WEEK,
        java.util.Calendar.MONDAY);
  } else {
    cal.set(java.util.Calendar.DAY_OF_WEEK,
        java.util.Calendar.THURSDAY);
  }
  return sdf.format(cal.getTime());
}
public static void main(String[] args) {
  java.util.List<java.util.Date> dates = new java.util.ArrayList<java.util.Date>();
  java.util.Calendar cal = java.util.Calendar
      .getInstance();
  String today = sdf.format(cal.getTime());

  cal.add(java.util.Calendar.DAY_OF_WEEK, -10);
  for (int i = 0; i < 20; i++) {
    dates.add(cal.getTime());
    cal.add(java.util.Calendar.DAY_OF_WEEK, 1);
  }
  for (java.util.Date d : dates) {
    if (sdf.format(d).equals(today)) {
      System.out.println("TODAY!");
    }
    System.out.println(calculateCorrectDate(d));
  }
}

}
