package com.sorald;
public class C337849{

    private static final String UFDD0 = "\ufdd0";

public String replaceBoth(String text, String token1, String token2) {
    if (text.contains(UFDD0) || token1.contains(UFDD0) || token2.contains(UFDD0)) throw new IllegalArgumentException("Invalid character.");
    return text.replace(token1, UFDD0).replace(token2, token1).replace(UFDD0, token2);
    }

}
