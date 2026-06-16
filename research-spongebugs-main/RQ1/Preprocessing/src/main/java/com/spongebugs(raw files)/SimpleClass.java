package com.sorald;


import java.text.SimpleDateFormat;
import java.util.Date;

public class SimpleClass {

    public Date datum1() {
        Date d = new Date();
        return d;
    }

    public String datum2(String str) {
        return str + new SimpleDateFormat("dd.MM.yyyy").format(new Date());
    }

}

