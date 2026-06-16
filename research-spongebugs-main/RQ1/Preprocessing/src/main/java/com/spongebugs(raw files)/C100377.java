package com.sorald;
import java.text.*;  
 class Decimals {  
  public static void main(String[] args) {  
    float f = 24.61835496354822f;  
    DecimalFormat form = new DecimalFormat("0.00");  
    System.out.println(form.format(f));  
  }  
}  

