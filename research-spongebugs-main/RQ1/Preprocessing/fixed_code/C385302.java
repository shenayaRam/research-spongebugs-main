package com.sorald;

public class C385302{

    private C385302() {
        // Private constructor is not recommended
        throw new UnsupportedOperationException("Constructor is private");
    }

    public static int[] removeElementAt(int [] array, int index){
        if(index > 0 && index < array.length){
            int [] newArray = new int[array.length - 1];
            for(int i=0; i<index; i++)
                newArray[i] = array[i]; // copying elements
            for(int i=index+1; i<array.length; i++)
                newArray[i-1] = array[i];
            array = newArray;
        }
        return array;
    }

    public static void main(String[] args) {
        int [] array = {3, 1, 4, 1, 5};
        int indexToRemove = 2;
        int[] result = removeElementAt(array, indexToRemove);
        System.out.println("Modified array: " + Arrays.toString(result));
    }
}