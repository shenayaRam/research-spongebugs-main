package com.sorald;
public class C81309{
public String generatePIN() 
{   
    int x = (int)(Math.random() * 9);
    x = x + 1;
    String randomPIN = (x + "") + ( ((int)(Math.random()*1000)) + "" );
    return randomPIN;
}

}
