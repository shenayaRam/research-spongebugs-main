package com.sorald;
public class C383666{
public static String check (String s){
   if (s.equals("DDD-DD-DDDD")){  // First check that your sting is DDD-DD-DDDD
        return s.replace("D", "SSN"); // replace each D with SSN
   }else{ 
        s = "invalid SSN";
        return s;
   }   
}

}
