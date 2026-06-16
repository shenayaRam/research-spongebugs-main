package com.sorald;
public class C127607{
private int getIntValue(String numberToParse) {
    if (numberToParse.contains("(")) {
        numberToParse = numberToParse.replaceAll("[(),]", "");
        return Integer.valueOf(numberToParse) * -1;
    } else {
        numberToParse = numberToParse.replaceAll("[,]", "");
        return Integer.valueOf(numberToParse);
    }
}

}
