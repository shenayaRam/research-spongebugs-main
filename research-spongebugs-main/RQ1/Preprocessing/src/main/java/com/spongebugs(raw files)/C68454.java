package com.sorald;
public class C68454{
// it will give you  current time in mille seconds

long startTime = System.currentTimeMillis();


// Mill second diffrence 

long  OnlineTimeMillis = System.currentTimeMillis()-startTime;


// time diff in mille seconds since  you are online 

float OnlineTimeSec = OnlineTimeMillis /1000F;

// time diff in Minutes  since  you are  online
float  OnlineTimeMin = OnlineTimeMillis /(60*1000F);

// time diff in Hours  since  you are online
float OnlineTimeHour = OnlineTimeMillis /(60*60*1000F);

// time diff in days  since  you are online  
float OnlineTimeDay = OnlineTimeMillis /(24*60*60*1000F);

}
