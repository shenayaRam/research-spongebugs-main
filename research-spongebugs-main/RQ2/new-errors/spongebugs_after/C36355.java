package com.sorald;
public class C36355{
public double getDouble(String str) {

    if (str != null) {

        if ("".equalsIgnoreCase(str)) {
            return 0;
        } else {
            return Double.parseDouble(str);
        }
    } else {
        return 0;
    }
}

}
