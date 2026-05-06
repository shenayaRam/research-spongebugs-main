package com.sorald;
public class C33200{
public static String removeStartingNonAlnums(String input) {
    // null check
    if (input == null) {
        return null;
    }
    // empty check
    else if (input.isEmpty()) {
        return "";
    }
    // pattern check
    else {
                              // | start of input
                              // | | negation of alpha-numeric category
                              // | |        | zero/more greedy quantifier
                              // | |        |   | replaces with empty
        return input.replaceAll("^\\P{Alnum}*", "");
    }

}

}
