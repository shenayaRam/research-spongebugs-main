package com.sorald;
public class C309762{
public String roundOff(float value){
    long factor = (long) Math.pow(10, 2);
    value = value * factor;
    long temp = Math.round(value);
    double result = (double) temp / factor;
    return ""+result;
}

}
