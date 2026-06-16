package com.sorald;
import java.io.File;
import java.io.IOException;
import java.util.*;
class St{
 public static void main(String args[]){
 File inFile=new File("H:\\Documents\\JavaEclipseWorkPlace\\ReadTextFile\\src\\txt.txt");
Scanner in=null;
Vector<Integer> arr=new Vector<Integer>(5,2); //5 is initial size of vector, 2 is increment in size if new elements are to be added
try {
    in=new Scanner(inFile);

    while(in.hasNextInt()){
         arr.addElement(in.nextInt());
    }
arr.trimToSize(); // This will make the vector of exact size
    System.out.println(arr.toString());
}
catch(IOException e){
    e.printStackTrace();
}
finally{
    in.close();
}
}
}

