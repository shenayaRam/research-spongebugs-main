package com.sorald;
public class Concept {    
    int num;    
    public static void main(String args[])    
    {    
        Concept obj1=new Concept();    // Only one Concept object created. The reference obj1 is pointing to it.
        Concept obj2=obj1;    // now 2 references obj1 and obj2 are pointing to the same object.
        obj1.num=100;    // since both references are pointing to the same object, the changes they make will be on the `same` object
        obj2.num=200;    
        System.out.println(obj1.num);    
        System.out.println(obj2.num);    
        //obj1.num=null;    

        obj2.num=500;    

        System.out.println(obj1.num);    
        System.out.println(obj2.num);    
    }   

}     

