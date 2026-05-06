package com.sorald;
   import java.lang.System;
    import java.lang.String;


    public class myMainClass {


        // native functions
        public native String printLine();
        /**
         * @param args
         */
        public static void main(String[] args) {
                // TODO Auto-generated method stub

                System.out.println("Hello world! in java");
                myMainClass m = new myMainClass();
                String s1 = m.printLine();

                System.out.println(s1);

        }

        static {
        System.loadLibrary("hello");
               }
    }

