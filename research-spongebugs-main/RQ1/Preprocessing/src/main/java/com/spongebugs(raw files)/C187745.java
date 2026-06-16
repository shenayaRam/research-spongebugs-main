package com.sorald;
public class C187745{
public String getValue(String line) {
    String[] values = line.split(" =");
    if (values.length == 1) {
        return "";
    } else {
        return values[1].trim();
    }
}

}
