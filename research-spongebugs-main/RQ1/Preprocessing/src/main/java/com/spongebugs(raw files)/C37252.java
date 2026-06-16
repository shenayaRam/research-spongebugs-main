package com.sorald;
public class C37252{
public static void main(String[] args) {
        // TODO Auto-generated method stub
        String s="#$%*1,123";
        String str[]=s.split(",");
        char ar1[]=str[0].toCharArray();
        char ar2[]=str[1].toCharArray();

        for(int x=0;x<ar1.length;x++){
            System.out.println("arr1 data "+ar1[x]);
        }

        for (int y=0;y<ar2.length;y++){
            System.out.println("arr2 data "+ar2[y]);
        }

    }

}
