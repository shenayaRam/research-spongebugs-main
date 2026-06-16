package com.sorald;

public class C219433 {
    // <end issue>
    private C219433() { // <start issue>
        // Private constructor to avoid implicit public access
    }

    public static void arrayCopy(Object arr1, int pos1, Object arr2, int pos2, int limit) {  
        if ((arr1 instanceof Object) && (arr2 instanceof Object))  {
            Object[] oArr1 = (Object[]) arr1;
            Object[] oArr2 = (Object[]) arr2;
            for (int i = 0; i < limit; i++) {
                oArr2[pos2] = oArr1[pos1];
                pos2++;
                pos1++;
            }
        }
    }
}