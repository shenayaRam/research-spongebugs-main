package com.sorald;
public class C332450{
double round(double number, int decimalPlaces) {
    if(decimalPlaces == 0) { // to remove all values after the dot
        return (int) number;
    }
    int format = (int) Math.pow(10.0, decimalPlaces);
    return (double) Math.round(format * number)  / format;
}

}
