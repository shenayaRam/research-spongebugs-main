package com.sorald;
public class PassByRefMain {

    public static void main(String[] args) {
        PassByRefMain m = new PassByRefMain();
        int[] number = new int[]{5};
        System.out.println(number[0]);
        m.changevalue(number);
        System.out.println(number[0]);  
    }

    public void changevalue(int [] number){
        number[0] = 9;
    }
}

