package com.sorald;
public class Application {
    public static void main(String[] args) {
        try {
            throw new Exception("my exception");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

