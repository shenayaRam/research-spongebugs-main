package com.sorald;
public class C292330{
public static void main(String[] args) { 

    String a = "13131300100 999 13131300200 999 13131300300 999 13131300400 999"; 

    String[] b = a.split(" "); 
    int len = b.length;
    for (int i = 0; i < len; i=i+2) {
         System.out.println(b[i]+" " + b[i+1]); 
    }

} 

}
