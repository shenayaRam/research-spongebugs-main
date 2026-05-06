package com.sorald;
class Glass { 
     int ounce;

     public Glass(int ounce) {
         this.ounce = ounce;
     }

     public void spill()
     {
       ounce = 0;
     }


     public void drink(int x){
        ounce = ounce-x;
     }

     public void fill(int x){
        ounce = ounce+x;
     }

     public int getOunce()
     {
       return ounce;  
     }


     public void report()
     {
       int x = getOunce();
       System.out.println("Glass has " + x + " ounces");
     }

} 

