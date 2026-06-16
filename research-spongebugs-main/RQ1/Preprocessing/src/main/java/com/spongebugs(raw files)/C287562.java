package com.sorald;
public class C287562{
public static double showPopulation(int dayNum, double organ, double dailyIncrease) {
    if(dayNum <= 1) {
        return organ;
    } else {
        return (1 + dailyIncrease) * showPopulation(dayNum - 1, organ, dailyIncrease);
    }
}

}
