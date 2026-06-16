package com.sorald;
public class C262451{
    public String removeDuplicates(String input){

    if(input.length() <= 1){
        return input;
    }
    char[] inputArray = input.toCharArray();

    int count = 0;

    for(int i = 1; i < input.length(); ++i){

        if(inputArray[i] != inputArray[count]) {
            inputArray[++count] = inputArray[i];
        }
    }


    return String.valueOf(inputArray, 0, count + 1);
}

}
