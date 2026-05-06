package com.sorald;
public class Vertex {

    private enum Shape {CONCAVE, CONVEX, UNDEFINED}

    private Shape shape;

    private int[] point;

    public Vertex() {
        point = new int[] {0, 0};
        shape = Shape.UNDEFINED;
    }

    public Shape getShape() {
        return shape;
    }

    public void setShape(Shape shape) {
        this.shape = shape;
    }
}

