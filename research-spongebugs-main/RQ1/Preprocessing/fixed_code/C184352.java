package com.sorald;
public class C184352{
    public String starOut(String str)
    {
        boolean lastIsStar = false;
        StringBuilder result = new StringBuilder();
        for(int i = 0; i < str.length(); i++)
        {
            char c = str.charAt(i);
            if(lastIsStar)
            {
                if(c != '*')
                {
                    lastIsStar = false;
                }
            }
            else if(c == '*')
            {
                lastIsStar = true;
                if(i-1 > -1)
                {
                   result.insert(0, c); // <start issue>
                }
            }
            else
            {
                result.append(c);
// <end issue>
                lastIsStar = false;
            }
        }
        return result.toString();
    }

}

-- The code is missing the use of the StringBuilder class.