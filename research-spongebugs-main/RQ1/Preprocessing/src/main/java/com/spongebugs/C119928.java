package com.sorald;
public class C119928{
private enum Kind {

    Coins, Notes
};

private enum Currency {

    // â€¦
    Ten(10, Kind.Notes),
    Five(5, Kind.Notes),
    Two(2, Kind.Coins),
    One(1, Kind.Coins);

    private int value;
    private Kind kind;
    private int count;

    private Currency(int value, Kind kind) {
        this.value = value;
        this.kind = kind;
    }
};

}
