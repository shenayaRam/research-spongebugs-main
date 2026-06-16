package com.sorald;

public class C111322 {
    // <end issue>
    static final int BLOCK_HIGH = 0;
    static final int BLOCK_LOW = 1;
    static final int ATTACK_HIGH = 2;
    static final int ATTACK_LOW = 3;

    public static int fightMath(int one, int two) {
        boolean player1Wins = handleAttack(one, two);
        boolean player2Wins = handleAttack(two, one);
        return encodeResult(player1Wins, player2Wins); 
    }

    private static boolean handleAttack(int one, int two) {
        return one == ATTACK_HIGH && two != BLOCK_HIGH
            || one == ATTACK_LOW && two != BLOCK_LOW
            || one == BLOCK_HIGH && two == ATTACK_HIGH
            || one == BLOCK_LOW && two == ATTACK_LOW;
    }

    private static int encodeResult(boolean player1Wins, boolean player2Wins) {
        return (player1Wins ? 1 : 0) + (player2Wins ? 2 : 0);
    }
}