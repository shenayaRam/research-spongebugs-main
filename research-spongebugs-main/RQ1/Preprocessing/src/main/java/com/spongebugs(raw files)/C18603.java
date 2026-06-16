package com.sorald;
public class C18603{
static String concatAll(Object[] things) {

    if (things == null)
    {
        return "";
    }

    StringBuffer result = new StringBuffer();
    for (int i = 0; i < things.length; i++) {
       result.append( things[i] );
    }
    String x = result.toString();
    return x;

}

}
