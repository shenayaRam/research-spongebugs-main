package com.sorald;
public class SuProcessHolder {
    // store the state of the process here - this would be your Process and streams as above
    // these should be non-static members of the class

    // this would be the singleton instance you'll use - it will be constructed once 
    // on first use
    private static SuProcessHolder singletonInstance = new SuProcessHolder();

    public SuProcessHolder() {
        // put your construction code in here to create an SU process
    }


    // this will access your SU process
    public static SuProcessHolder getInstance() { return singletonInstance; }
}

