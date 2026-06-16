package com.sorald;

public class C13133 {
    // <end issue>
    public static String filterDecode(String url) {
        url = url.replaceAll("&amp;", "&")
                 .replaceAll("&lt;", "<")
                 .replaceAll("&gt;", ">")
                 .replaceAll("'", "\'")
                 .replaceAll("&quot;", "\"")
                 .replaceAll("&nbsp;", " ")
                 .replaceAll("&copy;", "@")
                 .replaceAll("&reg;", "?");
        return url;
    }
}