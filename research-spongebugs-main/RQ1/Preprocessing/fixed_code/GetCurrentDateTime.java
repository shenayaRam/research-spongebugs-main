package com.sorald;

import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.Calendar;    

public class GetCurrentDateTime {
   public static void main(String[] args) {    
       DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd");
       //get current date time with Date()
       Date date = new Date();
       yourDate = dateFormat.format(date);
       
       // Print the saved date string
       System.out.println(yourDate); 
   }
}