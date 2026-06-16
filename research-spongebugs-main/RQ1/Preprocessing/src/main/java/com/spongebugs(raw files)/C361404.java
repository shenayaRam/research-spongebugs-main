package com.sorald;
public class C361404{
public static void main(String[] args) {
     double number = 6.57833;
      int num = (int) number % 1000;
      String output = String.format("%03d", num);
      System.out.println(output);

       number = 6.578336356630531E15;
       long num2 = (long) number % 1000;
       output = String.format("%03d", num2);
      System.out.println(output);
}

}
