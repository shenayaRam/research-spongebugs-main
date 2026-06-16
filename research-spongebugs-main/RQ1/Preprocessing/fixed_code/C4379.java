package com.sorald;
public class C4379 {
    public void main() {
        // Remove this unused "test" local variable. (CODE_SMELL, minor)
        int[][] test = new int[get()][];
        
        get(); // Call the get method to initialize test array.
    }
    
    int get() {
        return (int) (Math.random() * 10);
    }
}