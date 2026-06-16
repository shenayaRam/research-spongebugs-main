package com.sorald;
public class C180388{
public static void main(String[] args) {
    String x = "1.2.3";
    boolean hi = x.matches("[0-9].[0-9].[0-9]");
    //or x.matches("\\d{1,10}\\.\\d{1,10}\\.\\d{1,10}");
    //Where 1-> is the minimum digits and 10 is the maximum number of digits before .

    System.out.println(hi);
}

}
