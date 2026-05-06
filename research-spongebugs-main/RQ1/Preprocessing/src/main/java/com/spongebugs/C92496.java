package com.sorald;
public class C92496{
public static void read_doc_word(String line){       
    String[] tokens = line.split("\\s+");
    System.out.println("Doc ID:" + tokens[0]);
    System.out.println("Word ID:" + tokens[1]);
}

}
