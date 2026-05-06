package com.sorald;
public class C238040{
public static void main(String[] args) {
    String s = "(1,2)";
    System.out.println("x=" + s.substring(1, s.indexOf(",")));
    System.out.println("y=" + s.substring(s.indexOf(",")+1, s.length()-1));
}

}
