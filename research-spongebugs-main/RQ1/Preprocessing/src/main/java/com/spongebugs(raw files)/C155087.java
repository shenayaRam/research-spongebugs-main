package com.sorald;
public class C155087{
public enum CardSuit {
    SPADE(0), HEART(1), DIAMOND(2), CLUB(3);

    private final int value;
    CardSuit(int value) { this.value = value; }

    public static CardSuit of(int value) {
        for (CardSuit cs : values()) {
            if (cs.value == value) return cs;
        }
        throw new IllegalArgumentException("not a valid value: " + value);
    }
}
public static void main(String[] args) {
    CardSuit s = CardSuit.of(0);
    System.out.println(s);
}

}
