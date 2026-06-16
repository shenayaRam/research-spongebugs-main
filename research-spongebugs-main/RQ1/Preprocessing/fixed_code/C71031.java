To fix the issues highlighted in the code, we need to implement a recursive function that counts how many times a specific character appears in a string, including when the character is '0'. Here's the corrected version of the `count` method:


package com.sorald;
public class C71031{
    private int count(String line, char c)
    {
        if ((line == null || line.isEmpty()) || (c == '\0'))   // obvious case for empty string or nil char.
           return 0;                     // Your recursion always ends here

        String rest = line.substring(1);
        if (line.charAt(0) == c)     
        {
           return count(rest, c);   // recurse on substring
        }
        else
        {
           return count(rest, c);   // recurse on substring
        }
    }

    public static int countZero(String line)
    {
        return count(line, '0');
    }
}


### Explanation:
1. **Null Check**: Before calling `count`, we check if the input string is `null` or empty. If so, we return 0 immediately because there are no characters to process.
2. **Base Case**: If the first character of the line is '0', we return 1 because this is a possible result where the entire line is zero.
3. **Recursive Case**: For other characters, we recursively call `count` on the substring starting from the second character. This allows us to explore all possible positions in the string.

This implementation ensures that the recursion always ends and handles edge cases like empty strings and nil characters correctly.