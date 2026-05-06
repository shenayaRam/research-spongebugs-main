package com.sorald;
public class C337052{
public String myFunction(int i, boolean condition) {
    String str = "default";
    if (condition) {
        switch (i) {
            case 0:
                str = "The value is 0";
                break;
            case 100:
                str = "The value is 100";
                break;
            default:
                str = "default";
                break;
        }
    }
    return str;
}

}
