package com.sorald;
import java.util.EnumSet;

public class PokerGame {

    public enum Suit {
        SPADES, HEARTS, DIAMONDS, CLUBS
    }

    public enum Rank {
        ACE, TWO, THREE, FOUR, FIVE, SIX, SEVEN, EIGH, NINE, TEN, JACK, QUEEN, KING
    }

    public enum Card {
        ACE_OF_SPADES(Rank.ACE, Suit.SPADES), 
        TWO_OF_SPADES(Rank.TWO, Suit.SPADES), 
        THREE_OF_SPADES(Rank.THREE, Suit.SPADES), 
        FOUR_OF_SPADES(Rank.FOUR, Suit.SPADES), 
        FIVE_OF_SPADES(Rank.FIVE, Suit.SPADES);
        // the other cards left as an exercise for the reader (-;

        private Rank rank;
        private Suit suit;

        Card(Rank rank, Suit suit) {
            this.rank = rank;
            this.suit = suit;
        }

        public Rank rank() {
            return rank;
        }

        public Suit suit() {
            return suit;
        }
    }

    public static void main(String[] args) {
        EnumSet<Card> deck = EnumSet.allOf(Card.class);
        System.out.println(deck.size());
    }
}

