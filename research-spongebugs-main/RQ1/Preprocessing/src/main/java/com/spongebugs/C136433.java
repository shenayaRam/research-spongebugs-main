package com.sorald;
public class C136433{
public static boolean nearTen(int num) {
     if (num==10 || num==1){
          return true;
        }
      else if (num<10 && 10-num<2){
          return true;
          }
      else if (num%10<=2 || num%10>=8){
          return true;
          }
      else{
          return false;
          }     
}

}
