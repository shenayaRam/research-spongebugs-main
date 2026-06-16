package com.sorald;
public class C311770{
public static void main(String[] args) {
        String s = "asd,asdafs,123,456,789,asda,dsfds";
        System.out.println(s.replaceAll("(?<=\\d),(?=\\d)", "")); //positive look-behind for a digit and positive look-ahead for a digit.
// i.e, only (select and) remove the comma preceeded by a digit and  followed by another digit.
    }

}
