package com.sorald;
public class C115818{
String concatenateHorizontally(final String left, final String right) {

    String br = "\n";

    String[] lefts = left.split(br);
    String[] rights = right.split(br);

    if(lefts.length!=rights.length)
        throw new UnsupportedOperationException("This is where my time becomes money");

    StringBuilder sB = new StringBuilder();

    for (int i = 0; i < lefts.length; i++) {

        sB.append(lefts[i]);
        sB.append(rights[i]);
        sB.append(br);
    }

    return sB.toString();
}

}
