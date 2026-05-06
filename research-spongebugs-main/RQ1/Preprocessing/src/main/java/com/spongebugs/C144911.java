package com.sorald;
public class C144911{
public void alarm(String time, String alarmHour){
    System.out.println("time = " + time);
    System.out.println("alarmHour = " + alarmHour);

    if (time.equals(alarmHour)) {
        System.out.println("Alarm");
    }
}

}
