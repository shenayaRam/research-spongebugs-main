package com.sorald;
public class C62894{
public static String concatenateWithCurlyBraces(final String... strs) {
    final StringBuilder strBuilder = new StringBuilder();
    for (final String str: strs)
        strBuilder.append('{').append(str).append('}');
    return strBuilder.toString();
}

}
