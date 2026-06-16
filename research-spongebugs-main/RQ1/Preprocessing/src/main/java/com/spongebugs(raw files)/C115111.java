package com.sorald;
public class C115111{
protected Object foo(Object data) {
    Double[] values = new Double[6];  
    Object[] objectArr = (Object[]) data;
    int index = 0;
    for (Object object : objectArr) {
        values[index] = (Double)object;
        index++;
    }
    return Math.sqrt(Math.pow(values[0] - values[3], 2)
            + Math.pow(values[1] - values[4], 2)
            + Math.pow(values[2] - values[5], 2));
}

}
