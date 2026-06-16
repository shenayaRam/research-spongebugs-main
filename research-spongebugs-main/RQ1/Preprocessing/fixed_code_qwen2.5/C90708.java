package com.sorald;
public class C90708{
    private final Object obj;

    public C90708(Object obj){
        this.obj = obj;
    }

   public static String valueOf(Object obj) {
       return (obj == null) ? "null" : obj.toString();
   }
}