package com.sorald;
public class C191546{
public static float fitNumberEvenlyIntoAnother(float number, float numberToFitInto) {
    float result = numberToFitInto / number;
    if (result == Math.round(result))
        return result;
    return Float.NaN;
}

}
