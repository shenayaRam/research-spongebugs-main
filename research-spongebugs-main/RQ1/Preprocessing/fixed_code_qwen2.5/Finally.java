package com.sorald;
public class Finally {

    public void abc() throws OutOfMemoryError {
        try {
            throw new OutOfMemoryError();
        } finally {
            byte[] b = new byte[1024 * 1024 * 1024];
            System.out.println("finally");
        }
    }

    public static void main(String[] args) {
        try {
            abc();
        } catch (OutOfMemoryError e) {
            // Handle the exception if needed.
            e.printStackTrace();
        }
    }
}