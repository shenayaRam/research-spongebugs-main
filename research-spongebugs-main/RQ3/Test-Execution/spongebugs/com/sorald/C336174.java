package com.sorald;
public class C336174{
private static String replaceEach(String str, String[] searchWords, String[] replaceWords) {
    StringBuilder ret = new StringBuilder("");
    while (str.length() > 0) {
        int i;
        for (i = 0; i < searchWords.length; i++) {
            String search = searchWords[i];
            String replace = replaceWords[i];
            if (str.startsWith(search)) {
                ret.append(replace);
                str = str.substring(search.length());
                break;
            }
        }
        if (i == searchWords.length) {
            ret.append(str.substring(0, 1));
            str = str.substring(1);
        }
    }
    return ret.toString();
}

}
