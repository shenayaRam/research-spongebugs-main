package com.sorald;
public class C98509{
public double getSum(String dec)
{
   String[] nums = dec.split(" ");
   double total = 0;
   for(String a : nums)
       total += Double.parseDouble(a);
   return Math.round(total);
}

}
