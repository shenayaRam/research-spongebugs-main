package com.sorald;
public class C100354{
int sumString(String input)
{
    int output = 0;
    for (String token : input.split(" "))
    {
        try
        {
            output += Integer.parseInt(token);
        }
        catch (Exception error)
        {
        }
    }
    return output;
}

}
