package com.sorald;
public class C299419{
public static <T extends Number> Number increaseBalance (T amount){
    Number result = null;
    if (amount instanceof Integer) {
        result = new Integer((Integer) amount + 10);
    } else if (amount instanceof Double) {
        result = new Double((Double) amount + 10);
    } else {
        //do nothing
    }
    return result;
}

}
