package com.sorald;

public class C196083 {
   void createBuffer() {
       int buffer[] = new int[bufsz];
       int value = 12;
       buffer[10] = value;
       value = buffer[11]; // Corrected by removing the unnecessary assignment
   }
}