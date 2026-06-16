package com.sorald;

public class C66208 {
    private C66208() {}

    public static String expand(String word) {
        int stringLength = word.length();
        StringBuffer buffer = new StringBuffer();

        for (int i = 0; i < stringLength - 1; i++) {
            buffer.append(word.substring(i, i + 1));
            buffer.append("-");
        }
        buffer.append(word.substring(stringLength - 1, stringLength));

        return buffer.toString();
    }

    public static void main(String[] args) {
        String result = expand("example");
        System.out.println(result); // Expected output: "e-exa-ple"
    }
}
</code>