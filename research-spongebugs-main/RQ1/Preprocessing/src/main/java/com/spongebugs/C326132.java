package com.sorald;
public class C326132{
public static void Print_X (int num) {
    int j,i,dz=num-1;
    for(i=0;i<num;i++,dz-=2) {
        for(j=0;j<num;j++) 
            System.out.print((j==i || j==i+dz)?"X":" ");                        
        System.out.println();
    }        
}

}
