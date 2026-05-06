package com.sorald;
public class C13020{
public static boolean calcGreater(double a, double b){
  // return (a > b); /* why not a > b? */
  boolean greater = false;
  if (a > b){
    greater = true;
  }
  if (b > a){
    greater = false;
  }
  return greater;
}

}
