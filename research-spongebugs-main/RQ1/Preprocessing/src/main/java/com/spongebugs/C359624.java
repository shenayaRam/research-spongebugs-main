package com.sorald;
public class C359624{
public int calculateRate(int kmCount){
    int baseRate = 50;
    int[] stepRate = {45,35};
    int step = 10;
    int fare = 0;
    int threshold = 21;
    int beyondThresholdRate = 25;

    if(kmCount>0){
        fare = baseRate;
        fare += (kmCount - threshold)<0?0:(kmCount - threshold)*beyondThresholdRate;
        kmCount = kmCount - 1;
        for(int i=0;i<=((kmCount/step) + (kmCount%step>0?1:0));i++){
            fare += (kmCount/step)==0?(kmCount%step)*stepRate[i]:step*stepRate[i];
            kmCount -=step;
            if(i==stepRate.length-1) break;
        }
    }
    return fare;
}

}
