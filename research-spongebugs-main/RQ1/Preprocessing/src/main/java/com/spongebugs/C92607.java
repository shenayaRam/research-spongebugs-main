package com.sorald;
public class C92607{
public enum ReturnValues {
    NO_VERSION(0), VERSION_FOUND(1), ERROR(-1);

    private final int code;

    private ReturnValues(int code) {
        this.code = code;
    }

    public int getCode() {
        return this.code;
    }
}

}
