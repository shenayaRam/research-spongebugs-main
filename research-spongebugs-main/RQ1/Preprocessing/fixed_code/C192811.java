package com.sorald;
public class C192811 {
    private C192811() { }

    public static String[] splitByLength(String s, int chunkSize)  
    {  
        int arraySize = (int) Math.ceil((double) s.length() / chunkSize);

        String[] returnArray = new String[arraySize];  

        int index = 0;  
        for(int i = 0; i < s.length(); i += chunkSize)  
        {  
            if(s.length() - i < chunkSize)  
            {  
                returnArray[index++] = s.substring(i);  
            }   
            else  
            {  
                returnArray[index++] = s.substring(i, i+chunkSize);  
            }  
        }  

        return returnArray;  
    }
}