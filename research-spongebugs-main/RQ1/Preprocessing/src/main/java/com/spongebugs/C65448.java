package com.sorald;
public class C65448{
public boolean isCorrectInteger(int number){

    if ((number < 0) && (number % 2 == 0)) { //negative and even
        return true;
    } else if((number < 0) && (number % 2 == 1)) { // positive and odd
        return true;
    } else { // other cases
        return false;
    }
}

}
