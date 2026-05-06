package com.sorald;
public class C120031{
public enum CardRank {
    ACE(1),
    KING(10),
    QUEEN(10),
    JACK(10),
    TEN(10),
    NINE(9),
    EIGHT(8),
    SEVEN(7),
    SIX(6),
    FIVE(5),
    FOUR(4),
    THREE(3),
    TWO(2);

    private int value;

    private CardRank(int value) {
        this.value = value;
    }

    public static int caculateScore(int currentScore, CardRank rank) {
        if (currentScore <= 10 && rank == CardRank.ACE) {
            return currentScore + 11;
        }

        return currentScore + rank.value;
    }

    @Override
    public String toString() {
        return String.format("Rank: %s, Value: %d", name(), value);
    }

    public static void main(String[] args) {
        System.out.printf("Ace  1: %d%n", CardRank.caculateScore(11, CardRank.ACE));
        System.out.printf("Ace 11: %d%n", CardRank.caculateScore(10, CardRank.ACE));
    }
}

}
