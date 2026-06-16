package com.sorald;

public class C117327 {
    private String path;

    public C117327(String url) {
        if (url.contains("://")) {
            this.path = url.substring(url.indexOf("://")+3);
            this.path = url.substring(url.indexOf("/") + 1);
        } else {
            this.path = url.substring(url.indexOf("/")+1);
        }
    }

    public static String getPath(String url) {
        return path;
    }
}