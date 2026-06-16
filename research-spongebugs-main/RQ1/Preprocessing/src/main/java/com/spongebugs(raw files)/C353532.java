package com.sorald;
public class C353532{
private boolean containsNumbers(String name) {
    char[] chars = name.toCharArray();
    for (char c : chars) {
        if (Character.isDigit(c)) {
            return true;
        }
    }
    return false;
}

}
