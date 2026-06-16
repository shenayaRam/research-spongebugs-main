package com.sorald;
public class C191007 {
    String summer = new String(); // <end issue>

    public static void main(String[] args) {
        System.out.println("Summer is a " + summer); // <start issue>
        Summer summer1 = new Summer();
        System.out.println("Summer is another " + summer1); // <end issue>
    }
}

class Summer {
}