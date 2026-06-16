package com.sorald;
public class C108350{
public String[] getMerged(String host, String port, String filesToCopy) {
    String files[] = filesToCopy.split(",");
    String[] merged = new String[(2 + files.length)];
    merged[0] = host;
    merged[1] = port;
    System.arraycopy(files, 0, merged, 2, files.length);
    return merged;
}

}
