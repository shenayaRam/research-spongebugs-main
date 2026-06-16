package com.sorald;
class Mark {
   private final int value;
   public Mark(int value) {
       if (value < 1) {
            throw new IllegalArgumentException("Value " + value + " too small");
       } else if (value > 5) {
            throw new IllegalArgumentException("Value " + value + " too large");
       }
       this.value = value;
   }
   public boolean isPassing() {
       return value > 1;
   }
   public int getValue() {
       return value;
   }
}

