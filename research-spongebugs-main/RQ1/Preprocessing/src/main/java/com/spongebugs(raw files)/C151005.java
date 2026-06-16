package com.sorald;
public class C151005{
enum key {
    ABCD, XYZ;

    public static key getKeyFromString(String keyStr) {
        key rtnKey = null;
        if (keyStr != null) {
            for (key value : values()) {
                if (keyStr.equalsIgnoreCase(value.toString())) {
                    rtnKey = value;
                    break;

                }
            }
        }
        return rtnKey;

    }
}

}
