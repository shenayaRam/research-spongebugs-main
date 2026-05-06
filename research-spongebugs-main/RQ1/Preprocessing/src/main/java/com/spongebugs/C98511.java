package com.sorald;
public class C98511{
public float rnd (String st) {

    String[] v = st.split(" ");
    float sum = 0.0f;
    for (String s : v) {
        sum += Float.valueOf(s);
    }
    return(Math.round(sum));
}

}
