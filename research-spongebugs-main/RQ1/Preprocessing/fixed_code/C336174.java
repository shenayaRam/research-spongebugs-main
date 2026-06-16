package com.sorald;

public class C336174 {
    private static String replaceEach(String str, String[] searchWords, String[] replaceWords) {
        StringBuilder result = new StringBuilder();
        while (str.length() > 0) {
            int i;
            for (i = 0; i < searchWords.length; i++) {
                String search = searchWords[i];
                String replace = replaceWords[i];
                if (str.startsWith(search)) {
                    result.append(replace);
                    str = str.substring(search.length());
                    break;
                }
            }
            if (i == searchWords.length) {
                result.append(str.substring(0, 1));
                str = str.substring(1);
            }
        }
        return result.toString();
    }
}


**Explanation:**
In this revised code:
- We use a `StringBuilder` to efficiently build the final string by iterating through each word in `searchWords`.
- For each search word, we check if it starts with the current substring of `str`. If it does, we replace it and continue searching from the index after the found word.
- If no more matches are found, we simply append the remaining part of `str` to `result`.

This approach reduces the number of iterations needed and improves performance by avoiding unnecessary string concatenation.