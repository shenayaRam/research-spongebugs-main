package com.sorald;
public class C390757{
public enum Modules {
    ATTACK(0, 1, 2) { public int getCost() { return 2;} },
    MOVE  (3, 4, 5) {  }, // no method override
    SPAWN (6, 7)    { public int getCost() { return 1000;} };

    private final int[] vars;
    private Modules(int... vars) { this.vars = vars; }
    public int getCost() { return 1; }
    public int[] getVars() { return this.vars; }

    public enum AttackOptions {
        IDLE, NEAREST, SPAWN
    }
}

}
