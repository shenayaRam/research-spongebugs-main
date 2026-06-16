package com.sorald;
import java.util.concurrent.Callable;

public class C127975 implements Callable<String> {

    @Override
    public String call() throws Exception {
        System.out.println("Run");
        return null; // Remove or comment out this line to fix the issue
    }
}