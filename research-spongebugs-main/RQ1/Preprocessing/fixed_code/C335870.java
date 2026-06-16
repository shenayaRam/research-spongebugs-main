package com.sorald;
public class C335870 {

    private static String replace(String source, String[] targets, String[] replacements) throws IllegalArgumentException {
        if (source == null) {
            throw new IllegalArgumentException("The parameter \"source\" cannot be null.");
        }

        if (targets == null || replacements == null) {
            throw new IllegalArgumentException("Neither parameters \"targets\" or \"replacements\" can be null.");
        }

        if (targets.length == 0 || targets.length != replacements.length) {
            throw new IllegalArgumentException("The parameters \"targets\" and \"replacements\" must have at least one item and have the same length.");
        }

        String outputMask = source;
        for (int i = 0; i < targets.length; i++) {
            outputMask = outputMask.replace(targets[i], "%d"$s);
        }

        return String.format(outputMask, (Object[])replacements);
    }
}