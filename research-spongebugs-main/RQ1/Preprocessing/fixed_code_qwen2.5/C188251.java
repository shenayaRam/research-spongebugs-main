package com.sorald;

public class C188251 {
    public static void main(String[] args) {
        String[] array = new String[]{"HI", "BYE", null, "SUP", ":)"};

        // Sort:
        
        String[] newArray = new String[array.length];
        int index = 0;
// <end issue>

        for(int m = 0; m < newArray.length; m++){
            String leastString = null;
            int i = 0;
            for(i = 0; i < array.length; i++){
                if(leastString==null&&array[i]!=null){
                    leastString = array[i];
                    break;
                }
            }

            for(int j = i+1; j < newArray.length; j++){
                if(array[j]!=null){
                    if(array[j].compareTo(array[i])<0){
                        leastString = array[j];
                        i = j;
                    }
                }
            }
            if(i==newArray.length)break;
            newArray[m] = leastString;
            array[i] = null;
        }   


        for(String s : newArray){
            System.out.println(s);
        }
    }
}