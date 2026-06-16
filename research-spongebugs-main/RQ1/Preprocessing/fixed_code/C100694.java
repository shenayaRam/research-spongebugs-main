package com.sorald;
import java.io.*;
class FileReaderDemo {
  public static void main(String[] args) throws Exception
  { 
    FileReader fr = new FileReader("FileReaderDemo.java"); 
// Use try-with-resources or close this "BufferedReader" in a "finally" clause. (BUG, critical)
    BufferedReader br = new BufferedReader(fr); 
// <end issue>
    String s; 
    while((s = br.readLine()) != null) { 
        System.out.println(s); 
    } 
    fr.close(); 
  }
}