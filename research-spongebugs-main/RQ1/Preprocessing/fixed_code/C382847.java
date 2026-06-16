package com.sorald;

public class C382847 {
    public void badSwap(int var1, int var2) {
        int temp = var1;  // Remove this useless assignment to local variable "var1"
        var1 = var2;
        var2 = temp;
    }
}