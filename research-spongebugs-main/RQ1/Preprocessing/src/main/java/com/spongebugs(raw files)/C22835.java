package com.sorald;
public class C22835{
public int[] returnArray(boolean input) throws Exception {
    if(input) {
        return new int[]{1};
    }
    else {
        System.out.println("Not match");
        throw new Exception();
    }
}

}
