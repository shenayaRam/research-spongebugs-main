package com.sorald;
public class C186239{
private boolean isValid(String str)
{
    boolean found = false;
    boolean consecutive = false;
    for(char t : str.toCharArray())
    {
        if (!Character.isLetter(t) && t != '-' && t != ' ')
            return false;
        if (t == '-' && found)
        {
            consecutive = true;
            break;
        }
        if (t == '-' && !found)
        {
            found = true;
        }
        if (t != '-')
            found = false;
    }

    if (consecutive)
        return false;

    return str.chars().filter(z -> z == '-').count() <= 2;
}

}
