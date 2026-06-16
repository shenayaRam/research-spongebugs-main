package com.sorald;
public class C92957{
public static void main(String args[]) throws Exception {
    String valid = "925";
    int parsed = Integer.parseInt(valid); // works

    String invalid = "Hello World!";
    int error = Integer.parseInt(invalid); // throws NumberFormatException

    String empty = "";
    int error2 = Integer.parseInt(empty); // throws NumberFormatException
}

}
