package com.sorald;

public class C303117 {
    private String org;
    private String swapA;
    private String swapB;

    // <end issue>

    public static String swap(String org, String swapA, String swapB) {
        // Remove all unwanted characters
        org = org.replaceAll("[[\\]\\\\+*?(){}^$]", "");
        swapA = swapA.replaceAll("[[\\]\\\\+*?(){}^$]", "");
        swapB = swapB.replaceAll("[[\\]\\\\+*?(){}^$]", "");

        // Split the string into parts
        String[] split = org.split(swapA);

        // Create a StringBuilder to build the result
        StringBuilder builder = new StringBuilder(org.length());

        // Iterate over each part and replace occurrences of swapB with swapA
        for (int i = 0; i < split.length; i++) {
            builder.append(split[i].replace(swapB, swapA));
            if (i != (split.length - 1)) {
                builder.append(swapB);
            }
        }

        // Return the result
        return builder.toString();
    }
}