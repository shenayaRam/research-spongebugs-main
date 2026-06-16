package com.sorald;
public class C353530{
private boolean containsNumbers(String name) {
    char[] chars = name.toCharArray();
    for (char c : chars) {
        if (c > 47 && c < 58) {
            return true;
        }
    }
    return false;
}

}
