package com.sorald;
public class C203932{
    public static void main(String[] args) {
    String regex = "\\d*(\\.\\d*)?+\\sTO\\s\\d*(\\.\\d*)?";
    System.out.println("4 TO 6.1".trim().matches(regex));
    System.out.println("4.3 TO 3.5".trim().matches(regex));
    System.out.println("3 TO 5".trim().matches(regex));
    System.out.println("4.1 TO 6".trim().matches(regex));
}

}
