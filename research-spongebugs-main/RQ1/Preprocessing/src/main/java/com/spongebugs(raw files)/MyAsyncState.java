package com.sorald;
public class MyAsyncState{

    private Boolean state;

    public void setResult(boolean b){
        this.state = b;
        doIt();
    }

    private void doIt(){
        // do what you want 
        // show popup for example
    }
}

