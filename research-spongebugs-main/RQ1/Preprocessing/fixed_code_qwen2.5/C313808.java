package com.sorald;

public class C313808 {

    }

    public static double Larger(double[] scoresRecived) {
        double largestScore = 0;
        for (int i = 0; i < 8; i++)
        {
            if (scoresRecived[i] > largestScore)
                largestScore = scoresRecived[i];
        }
        return largestScore;
    }

}