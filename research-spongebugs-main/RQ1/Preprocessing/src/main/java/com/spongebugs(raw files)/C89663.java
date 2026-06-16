package com.sorald;
public class C89663{
public void checkPosCardNoAndMask(String cardNo) {
        if (cardNo.matches("[0-9]{13,}")) {
            System.out.println("Consecutive found!!");
        } else {
            System.out.println("Consecutive not found!!");
        }    
    }

}
