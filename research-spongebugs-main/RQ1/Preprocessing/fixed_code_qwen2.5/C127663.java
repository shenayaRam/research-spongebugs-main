package com.sorald;

import java.io.File;
import java.util.regex.Matcher;

public class C127663 {
    private C127663() {}

    public static String removeExtension(String file) {
        return file.replaceFirst("[.][^.]+$", "");
    }
}