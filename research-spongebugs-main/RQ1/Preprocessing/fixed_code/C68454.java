package com.sorald;
public class C68454 {
    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();
        
        // Mill second diffrence 
        long OnlineTimeMillis = System.currentTimeMillis() - startTime;
        
        // time diff in mille seconds since you are online 
        float OnlineTimeSec = OnlineTimeMillis / 1000F;
        
        // time diff in Minutes  since  you are  online
        float OnlineTimeMin = OnlineTimeMillis / (60 * 1000F);
        
        // time diff in Hours  since  you are online
        float OnlineTimeHour = OnlineTimeMillis / (60 * 60 * 1000F);
        
        // time diff in days  since  you are online  
        float OnlineTimeDay = OnlineTimeMillis / (24 * 60 * 60 * 1000F);
        
        System.out.println("Current Time: " + startTime);
        System.out.println("Online Time in Seconds: " + OnlineTimeSec);
        System.out.println("Online Time in Minutes: " + OnlineTimeMin);
        System.out.println("Online Time in Hours: " + OnlineTimeHour);
        System.out.println("Online Time in Days: " + OnlineTimeDay);
    }
}