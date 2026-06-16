package com.sorald;
public class C355645{
    public static void main(String[] args) {
        int i = 0; // Remove this unused "i" local variable. (CODE_SMELL, minor)
        i += 1; // Remove this useless assignment to local variable "i". (CODE_SMELL, major)
    }
}