package com.sorald;
public class C256549{
 public String generateColor(int redVal, int blueVal, 
                             int greenVal, int alphaVal) {
     return String.format("0x%02x%02x%02x%02x", alphaVal & 0xFF,
         redVal & 0xFF, greenVal & 0xFF, blueVal & 0xFF);
 } 

}
