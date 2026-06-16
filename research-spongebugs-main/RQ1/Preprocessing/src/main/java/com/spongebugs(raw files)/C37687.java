package com.sorald;
public class C37687{
public static char[] getDigits(final char[] array){
    final StringBuilder builder = new StringBuilder();
    for(final char c : array)
        if(Character.isDigit(c))
            builder.append(c);
    return builder.toString().toCharArray();
}

}
