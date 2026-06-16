package com.sorald;

public class C258839 {
    private int touchAngle;
    private float angle;
    private float deltaTime; // Time it took to render last frame, typically in miliseconds
    private float amountToTurnPerSecond;

    public void update() {
        if ((int)angle != touchAngle) angle += (deltaTime * amountToTurnPerSecond);
        // <end issue>
    }
}