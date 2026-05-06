package com.sorald;
public class goFuncTest {

    //static instance initialiser
    static { 
        System.out.print("4 ");                 
    } 

    //instance initialiser
    {               
        System.out.print("2 ");            
    } 

    //Constructor
    goFuncTest(){
        System.out.print("1 ");                
    }

    //Class method
    void go(){ 
        System.out.print("3 ");                
    } 


    public static void main(String[] args){ 
        new goFuncTest().go(); 
    } 

} 

