package com.sorald;
public class C292337{
 public static void main(String[] args) { 

     String a = "13131300100 999 13131300200 999 13131300300 999 13131300400 999"; 
     String delimiter = " 999";

     String[] b = a.split(delimiter); 
     for (String c : b) { 
         System.out.println(c.trim() + delimiter); 
     } 

 } 

}
