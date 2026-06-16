package com.sorald;
public class C204953 {
    public static void main(String[] args) {
        // Insert code here

         String A_Old="010.011.100.000.111.001.011.000.101.110";
         String A_new = "";
         String newe[]=A_Old.split("\\.000");

         for(int i=newe.length-1;i>=0;i--){
             A_new+=newe[i];
// <end issue>

         }
         System.out.print(A_new.replaceFirst("\\.", ""));
    }

}