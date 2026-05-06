package com.sorald;
public class C103490{
public enum TriangleType {
    NOT_A_TRIANGLE("Not a triangle"),
    RIGHT("Right"),
    EQUILATERAL("Equilateral"),
    ISOSCELES("Isosceles"),
    SCALENE("Scalene");

    private String name;

    TriangleType(String name) {
        this.name = name;
    }

    public String toString() {
        return this.name;
    }
}

}
