package com.sorald;
public class C404665{
public static int max(int a, int b, int c, int d) {

   int tmp1 = a > b ? a : b;
   int tmp2 = c > d ? c : d;

   return tmp1 > tmp2 ? tmp1 : tmp2;
}

}
