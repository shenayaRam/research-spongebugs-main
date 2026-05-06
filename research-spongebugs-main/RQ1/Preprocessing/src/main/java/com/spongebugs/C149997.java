package com.sorald;
public class C149997{
public static boolean stopAtRange(double number, double current, double accuracy) {
  return Math.abs(current - number) <= accuracy;
}

}
