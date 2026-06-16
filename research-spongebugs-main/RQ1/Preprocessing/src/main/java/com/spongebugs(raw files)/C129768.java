package com.sorald;
class IntegerStream extends stream<Integer> {
    private Integer InitialV;

    public IntegerStream(Integer InitialV) {
        this.InitialV = InitialV;
    }

    public Integer next() {
        InitialV = InitialV.intValue() + 1;
        return InitialV;
    }

    @Override
    public Integer data() {
        return InitialV;
    }

}

abstract class stream<T> {
    public abstract T data();
}

