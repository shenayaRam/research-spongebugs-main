package com.sorald;
public class C224152{
private static String formatSeconds(long seconds) {
  return (seconds != 1) ? String.format(
      "%d seconds", seconds) : "1 second";
}

}
