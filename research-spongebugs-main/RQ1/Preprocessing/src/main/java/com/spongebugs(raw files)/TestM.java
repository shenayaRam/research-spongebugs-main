package com.sorald;


import java.util.ArrayList;

public class TestM {


    interface C{
        public void print(int i ); 
    }

    public TestM() {

        ArrayList<C> list = new ArrayList<TestM.C>();

        for(int i=0; i< 10; i++ ){
            final  int aa = i;
            list.add(new C() {
                public void print(int  a) {
                    System.out.println(Integer.toString(aa + a).toUpperCase()); 
                }
            }); 
        }

        for(C c : list){
            c.print(12); 
        }
    }


    public static void main(String[] args){
        new TestM(); 
    }

}

