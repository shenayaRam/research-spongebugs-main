/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.sorald;


/**
 *
 * @author Arijit
 */
public class Contact {
    private String name;
    private int number;

    public Contact(int number,String name) {
        this.name = name;
        this.number = number;
    }

    public String getName() {
        return name;
    }

    public int getNumber() {
        return number;
    }

    public static Contact createContact(int number, String name){
        return new Contact(number,name);
    }



}

