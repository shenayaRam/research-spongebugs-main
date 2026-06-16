package com.sorald;
public class C265724{
    public static void main(String[] args) {
        String[] Test = new String[]{"1","2","3","4","5","6","7","8","9"};
        for(int i = 1; i <= Test.length; i++) {
            System.out.print(Test[i - 1]+" ");
            if(i % 3 == 0)
               System.out.println();
        }
    }

}
