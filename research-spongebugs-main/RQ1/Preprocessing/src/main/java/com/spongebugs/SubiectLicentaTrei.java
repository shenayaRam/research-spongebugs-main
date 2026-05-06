package com.sorald;
 public class SubiectLicentaTrei {
        public static void main(String args[]) {
            double d = 12.34; // local variable `d`'s value is 12.34                 
            ScadeUnitate su = new ScadeUnitate();
            su.scadeUnitate(d);  // passing 12.34 to constructor.
            System.out.println(d);
        }
    }

    class ScadeUnitate {
        public void scadeUnitate(double d) {  // another local variable `d` (different from original one). Also `d` is of a primitive type (`double`)
            d = d - 1.0;       // the second local variable d being changed. The first d is untouched.
        }
    }

