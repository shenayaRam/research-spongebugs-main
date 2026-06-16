package com.sorald;
public class C225481{
public enum StarsReward {   

    LEVEL_1(1),LEVEL_2(3),LEVEL_3(2);

    private int stars;

    private static int starsTotal;

    StarsReward(int stars) {
        this.stars = stars;
        addToStarsTotal(stars);
    }

    public int getStars() {
        return stars;
    }

    private static void addToStarsTotal(int stars) {
    starsTotal += stars;    
}

    public static int getStarsTotal() {
        return starsTotal;  
    }

}

}
