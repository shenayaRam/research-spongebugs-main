package com.sorald;
public class C148509{
   static String removeAll(char c, String s) {

        StringBuilder to_return = new StringBuilder("");

        while(true) {
            if ("".equals(s))
                break;


            char c2 = s.charAt(0); //take first character of string 
            if (c2 != c) //check if char is diffrent, append it to result string else skip that same char using substring(1)
            {
                to_return.append(c2);
            }

            s = s.substring(1); //skip char if it is found to remove it from final result string. again in next while loop 
                                //do the same process..fetch first chr and compare with our supplied char
        }

        return to_return.toString(); // won't be reached

        }

}
