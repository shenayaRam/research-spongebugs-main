package com.sorald;
public class C269841{
    public static String invert(String input) 
    {

        StringBuilder temp = new StringBuilder("");

        //Iterate thru all of the characters in the string, in order of first to last
        for(int i = 0; i < input.length(); i++)
        {
            if (input.charAt(i) == '0') {
                temp.append("1");
            } else {
                temp.append("0");
            }
        }
        return temp.toString();
    }

}
