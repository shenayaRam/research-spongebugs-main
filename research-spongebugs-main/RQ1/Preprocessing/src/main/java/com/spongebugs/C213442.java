package com.sorald;
import java.io.*;

    class Sys
    {
        public static void main ( String [ ] args ){
        System.setOut(new PrintStream(new OutputStream(){
            @Override
                public void write(int b){
            }
            }));
        System.out.println("Hello World!");
        }
    }

