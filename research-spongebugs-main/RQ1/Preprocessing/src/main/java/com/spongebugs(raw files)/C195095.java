package com.sorald;
public class C195095{
public static void main(String[] args) {
    // TODO Auto-generated method stub
    String mystring = "   brains    T1*   C+   ";
    System.out.println("-"+mystring.replaceAll("(^\\s+|\\s+$|(?<=\\w+.?\\s)\\s+)", "")+"-");
}

}
