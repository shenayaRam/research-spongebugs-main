package com.sorald;
public class C305647{
enum A {
   VALUE_ONE(0),
   SIZE(1),
   ;

   int value;

   private A( int value) {
      this.value = value;
   }

   public int getValue() {
       return this.value;
   }
}

int[] x = new int[A.SIZE.getValue()];
int var = x[A.VALUE_ONE.getValue()];

}
