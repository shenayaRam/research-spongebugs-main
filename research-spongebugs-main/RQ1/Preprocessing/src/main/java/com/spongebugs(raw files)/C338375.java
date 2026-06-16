package com.sorald;
public class C338375{
synchronized void getToStart() throws InterruptedException{
    wait();
}

synchronized void StartRace() throws InterruptedException{
    Thread.sleep(1000);
    notifyAll();
}

}
