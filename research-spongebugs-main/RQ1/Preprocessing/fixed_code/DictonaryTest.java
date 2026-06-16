To fix the issues in the given Java code, we need to correct the `Integer` constructor calls. The problematic constructor is used in the `Hashtable` class, which takes an integer as a parameter and creates a new object with that value. However, this is not necessary for the basic use of `Hashtable`.

Here's the corrected version of the code:


package com.sorald;
import java.util.Dictionary;
import java.util.Hashtable; // <-- Needed for Hashtable
import java.util.Enumeration;

public class DictonaryTest  
 {
     public static void main(String[] args) 
     {
         Dictionary d = new Hashtable(); // <-- Initialise d with a Hashtable

         d.put(1, 100);
         d.put(2, 200);
         d.put(3, 300);
         d.put(4, 400);
         d.put(5, 500);

         System.out.println("Size of dictionary : " + d.size());
         Enumeration ekey = d.keys();
         Enumeration eelement = d.elements();

         System.out.println("Keys in the Dictionary...");
         while(ekey.hasMoreElements()){
             System.out.println(ekey.nextElement() + "\t");
         }

         System.out.println("Elements in the Dictionary...");
         while(eelement.hasMoreElements()){
             System.out.println(eelement.nextElement() + "\t");
         }

     }
 }


In this corrected code, we have removed the `Integer` constructor from the `Hashtable` class. Instead, we directly use a `Dictionary` object to store integer key-value pairs. The `size()` method is used to get the number of key-value pairs in the dictionary, and `keys()` and `elements()` methods are used to retrieve the keys and elements in the dictionary respectively.