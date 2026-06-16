package com.sorald;
interface Calculable {
    float getCircumference(float r);
    float getArea(float r);
}

abstract class GeometryShape implements Calculable {
    public static final float PI = 3.14159f;
    public abstract float getCircumference(float r);
    public abstract float getArea(float r);
    public abstract void draw();
}

