package com.sorald;

public class C332720 {

    public static String simultaneousReplace(String subject, String... pairs) {
        if (pairs.length % 2 != 0) throw new IllegalArgumentException(
            "Strings to find and replace are not paired.");
        
        StringBuilder sb = new StringBuilder();
        outer:
        for (int i = 0; i < subject.length(); i++) {
            for (int j = 0; j < pairs.length; j += 2) {
                String find = pairs[j];
                if (subject.regionMatches(i, find, 0, find.length())) {
                    sb.append(pairs[j + 1]);
                    i += find.length() - 1;
                    continue outer;
                }
            }
            sb.append(subject.charAt(i));
        }
        return sb.toString();
    }
}