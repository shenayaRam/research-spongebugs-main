package com.sorald;
public class IClass {

      private final Object lockDraw = new Object();
      private final Object lockFoo = new Object();

      public void draw() {
          synchronized(lockDraw) {
             //method draw
          }
      }

      public void foo() {
          synchronized(lockFoo) {
             //method foo
          }
      }
}

