package com.sorald;
public class C182127{
public boolean startHi(String str) {
  if (str.length() < 2) return false;
    else{
        String firstTwo = str.substring(0,2);
          if ("hi".equals(firstTwo)) {
            return true;
           }
              else {
                 return false;
              }
          }
   }

}
