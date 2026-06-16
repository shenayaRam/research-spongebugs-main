package com.sorald;
public class C142624{
private String removeTextBetweenTwoChars(String wikitext, char startChar, char endChar)
{
    char[] chararray = wikitext.toCharArray();//All characters in Wikipage
    char[] result = new char[chararray.length];;//Characters between spezified chars including those chars
    int stack = 0;//Stack for processing
    int resultCounter = 0;

    for (int i = 0; i < chararray.length; i++)
    {
        char c = chararray[i];
        if (c == startChar && i+1 < chararray.length && chararray[i+1] == startChar)
        {
            stack++;
            i++;
        }
        else if (chararray[i] == endChar && i+1 < chararray.length && chararray[i+1] == endChar)
        {
            stack--;
            i++;
        }
        else if (stack == 0)
        {
            result[resultCounter] = chararray[i];
            resultCounter++;
        }
    }
    return new String(result);
}

}
