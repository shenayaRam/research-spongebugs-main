package com.sorald;


import java.util.*;

public class Q24661336 {

    private static final int DATA_SET_LENGTH = 30;

    public static void main(String[] args) {
        Map<String, String> dictionary = new HashMap<String, String>() {{
            put("aaba", "a");
            put("aaa", "ab");
            put("aba", "bb");
        }};
        String input = "";
        for (int i = 0; i < DATA_SET_LENGTH; i++) {
            input += "a";
            if (!reduceNaive(input, dictionary).equals(reduceFast(input, dictionary))) {
                 throw new RuntimeException("fast but wrong, dude :(");
            }
        }
    }

    private static String reduceNaive(String input, Map<String, String> dictionary) {
        Set<String> sink = new TreeSet<>((o1, o2) -> o1.compareTo(o2));
        long time = System.currentTimeMillis();
        reduceNaive(input, dictionary, sink);
        time = System.currentTimeMillis() - time;
        System.out.println("reduce naive took " + time + " ms");
        if (sink.isEmpty()) {
            return input;
        }
        final String result = sink.iterator().next();
        sink.clear();
        return result;
    }

    private static void reduceNaive(String input, Map<String, String> dictionary, Set<String> sink) {
        for (Map.Entry<String, String> entry : dictionary.entrySet()) {
            String pattern = entry.getKey();
            for (int i = 0; i <= input.length() - pattern.length(); i++) {
                if (pattern.equals(input.substring(i, i + pattern.length()))) {
                    String replaced = input.substring(0, i) + entry.getValue() + input.substring(i + pattern.length());
                    if (sink.add(replaced)) {
                        reduceNaive(replaced, dictionary, sink);
                    }
                }
            }
        }
    }

    private static String reduceFast(String input, Map<String, String> dictionary) {
        Set<String> sink = new TreeSet<>((o1, o2) -> o1.compareTo(o2));
        long time = System.currentTimeMillis();
        reduceFast(input, dictionary, sink);
        time = System.currentTimeMillis() - time;
        System.out.println("reduce fast took " + time + " ms");
        if (sink.isEmpty()) {
            return input;
        }
        final String result = sink.iterator().next();
        sink.clear();
        return result;
    }

    private static void reduceFast(String input, Map<String, String> dictionary, Set<String> sink) {
        final Iterator<String> it = sink.iterator();
        int min = -1;
        if (it.hasNext()) {
            min = it.next().length();
        }
        for (Map.Entry<String, String> entry : dictionary.entrySet()) {
            String pattern = entry.getKey();
            for (int i = 0; i <= input.length() - pattern.length(); i++) {
                if (pattern.equals(input.substring(i, i + pattern.length()))) {
                    String replaced = input.substring(0, i) + entry.getValue() + input.substring(i + pattern.length());
                    if (min != -1 && replaced.length() >= min) {
                        continue;
                    }
                    if (sink.add(replaced)) {
                        min = Math.min(min, replaced.length());
                        reduceFast(replaced, dictionary, sink);
                    }
                }
            }
        }
    }
}

