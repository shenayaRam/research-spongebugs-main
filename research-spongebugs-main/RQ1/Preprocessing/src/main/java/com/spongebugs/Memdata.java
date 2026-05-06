package com.sorald;
public class Memdata{

    private static Memdata instance = null; 
    private String userobject;

   public static Memdata getInstance(){
        if ( instance == null){
            instance = new Memdata();
        }
        return instance;
    }

   public String getuserobject() {
        return userobject;
    }

    public void setuserobject(String userobject) {
        this.userobject= userobject;
    }
}

