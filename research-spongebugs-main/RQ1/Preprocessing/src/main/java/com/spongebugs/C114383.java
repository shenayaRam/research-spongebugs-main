package com.sorald;
public class C114383{
protected Double foo(Double[] data) {
    Double[] values = data;    //Line-A
    return Math.sqrt(Math.pow(values[0] - values[3], 2)
            + Math.pow(values[1] - values[4], 2)
            + Math.pow(values[2] - values[5], 2));
}

}
