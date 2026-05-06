package com.sorald;
public class C365934{
   public String printArray(String[] platfomrs){
        StringBuilder result = new StringBuilder("");
        for(String code:platfomrs)
            result.append(result + code + " ");

        return result.toString();
    }

}
