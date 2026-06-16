package com.sorald;

class C137394 {
    // Initialize the static variable
    private static volatile int num = 0;

    // Method to increment the number
    public void increment() {
        num++;
    }

    // Main method to demonstrate incrementation
    public static void main(String[] args) {
        C137394 c = new C137394();
        c.increment(); // Incrementing the number
        System.out.println("The current number is: " + c.num); // Output the incremented number
    }
}