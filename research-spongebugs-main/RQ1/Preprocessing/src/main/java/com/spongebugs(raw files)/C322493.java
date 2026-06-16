package com.sorald;
public class C322493{
public int loneSum(int a, int b, int c) {

  int sum = a+b+c;

  if (a==b) sum -= a*2;
  if (b==c) sum -= b*2;
  if (c==a) sum -= c*2;
  if (sum<0) sum=0;

  return sum;  
}

}
