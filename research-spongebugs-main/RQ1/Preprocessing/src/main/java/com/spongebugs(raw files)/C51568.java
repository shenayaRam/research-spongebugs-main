package com.sorald;
public class C51568{
public float myPow(float x, float p) {
    double dblResult = Math.pow(x, p);
    float floatResult = (float)dblResult; // <-- Change to something safe. It may easily overflow. 
    return floatResult;
}

}
