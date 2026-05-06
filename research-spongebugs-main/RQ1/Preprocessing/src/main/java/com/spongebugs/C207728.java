package com.sorald;
public class C207728{
public boolean areTheSame(String mystring) {

        //if you want to compare ignoring the upper cases
        //mystring = mystring.toLowerCase();

        if(mystring.substring(0, 1).equals(
                         mystring.substring(mystring.length()-2, 
                                            mystring.length()-1))){
            return true;
        }
        else return false;

}

}
