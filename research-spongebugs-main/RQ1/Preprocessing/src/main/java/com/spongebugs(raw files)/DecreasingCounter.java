package com.sorald;
public class DecreasingCounter {
private int value;  // instance variable that remembers the value of the counter
int valueInitial;            

public DecreasingCounter(int valueAtStart) {
    this.valueInitial = valueAtStart;
    this.value=this.valueInitial;
}  

public void reset(){
    this.value = 0; //Not sure what you want to do here
}

public void countDown(){
    this.value--;
}  

public void setInitial(){
    this.value = this.valueInitial;
}
}

