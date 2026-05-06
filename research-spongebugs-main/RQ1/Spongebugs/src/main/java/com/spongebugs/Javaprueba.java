package com.sorald;
    import java.util.ArrayList;

    public class Javaprueba {

    public static void main(String[] args) {
        int[] myarray = {10,1,2,3,10,4,5,10,6,7,10,8,10};
        int splitterInt = 10;
        int j = 0;
        int k = 0;
        ArrayList<Integer> tempArray = new ArrayList<Integer>();
        ArrayList<ArrayList<Integer>> arrayOfIntList = new ArrayList<ArrayList<Integer>>();

        for(int i=0; i<myarray.length; i++){

            if(myarray[i] != splitterInt){
                tempArray.add(j, myarray[i]);
                j++;                          
            }else{
                if(!tempArray.isEmpty()){
                    arrayOfIntList.add(k, tempArray);
                    k++;
                    tempArray = new ArrayList<Integer>();
                    j=0;
                }
            }

            if(i == myarray.length-1 && !tempArray.isEmpty()){
                arrayOfIntList.add(k, tempArray);
            }
        }
    }
}

