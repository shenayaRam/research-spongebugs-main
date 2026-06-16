package com.sorald;
public class C75077{

private static int trySeparator(final String input, final String separator)
{
    int ret = input.indexOf(separator);
    if (ret == -1)
        return ret;
    return ret == input.lastIndexOf(separator) ? ret : -1;
}

// Fix the above code to address the issues highlighted in the comments.