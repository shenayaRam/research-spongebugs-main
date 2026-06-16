package com.sorald;
public class C358436{
        public static int[] calculatePlayerScore(boolean userAnswer[], int playerScore[], int playerCount) {

        for (int i = 0; i < 1; i++) {
            playerScore[i] = 0;
            for (int ii = 0; ii < userAnswer.length; ii++) {
                if (userAnswer[ii]) {
                    playerScore[i] += 1;
                }
            }
        }

        return playerScore;

    }

}
