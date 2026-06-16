package com.sorald;

import java.util.concurrent.atomic.AtomicInteger;

public class C212062 {
    private final AtomicInteger agentPosX;
    private final AtomicInteger agentPosY;

    public static C212062 instance() {
        return new C212062();
    }

    public int getAgentPosX() {
        return agentPosX.get();
    }

    public void setAgentPosX(int x) {
        agentPosX.set(x);
    }

    public int getAgentPosY() {
        return agentPosY.get();
    }

    public void setAgentPosY(int y) {
        agentPosY.set(y);
    }
}