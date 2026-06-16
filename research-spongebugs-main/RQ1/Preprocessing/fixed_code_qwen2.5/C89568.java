<code>
package com.sorald;

public class C89568 {

private C89568() {}

public static int countChar (String message, char e)
{
    int charOccurences = 0;

    for (int i = 0 ; i < message.length () ; i++)
    {
        if (message.charAt (i) == e)
        {
            charOccurences++;
            message = message.substring (0, i) + message.substring (i + 1);
            return countChar (message, e); 
        }

    }
    return charOccurences;
}
</code>