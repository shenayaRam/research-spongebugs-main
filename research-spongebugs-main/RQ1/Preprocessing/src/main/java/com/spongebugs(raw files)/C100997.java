package com.sorald;
class Pair<T, K> {
    protected T firstEntry;
    protected K secondEntry;

    public Pair(T firstEntry, K secondEntry) {
        this.firstEntry = firstEntry;
        this.secondEntry = secondEntry;
    }
}

class SingleTypePair<T> extends Pair<T, T> {

    public SingleTypePair(T firstEntry, T secondEntry) {
        super(firstEntry, secondEntry);
    }
}

