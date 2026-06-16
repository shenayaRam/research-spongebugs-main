package com.sorald;
public class C261835 {

    public C261835(String name) {
        this.name = name;
    }

    public static int getHeight() {
        return Height;
    }

    public static int getWeight() {
        return Weight;
    }

    public static double calculateBMI(int height, int weight) {
        return weight / (height * height);
    }

    public static void main(String[] args) {
        C261835 myC = new C261835("Alice");
        System.out.println("Name: " + myC.name);
        System.out.println("Height: " + myC.getHeight() + " cm");
        System.out.println("Weight: " + myC.getWeight() + " kg");
        System.out.println("BMI: " + myC.calculateBMI(1.85f, 70f));
    }
}