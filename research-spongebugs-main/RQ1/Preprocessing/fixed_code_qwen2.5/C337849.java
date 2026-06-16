package com.sorald;
public class C337849 {
    public String replaceBoth(String text, String token1, String token2) {
        if (!text.contains("\ufdd0") || !token1.contains("\ufdd0") || !token2.contains("\ufdd0")) 
            throw new IllegalArgumentException("Invalid character.");
        
        return text.replace(token1, "\uffdd0").replace(token2, token1).replace("\ufdd0", token2);
    }
}