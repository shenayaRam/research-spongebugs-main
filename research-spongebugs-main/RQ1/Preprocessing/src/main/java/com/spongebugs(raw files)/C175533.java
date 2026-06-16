package com.sorald;
public class C175533{
private String getDecorator(int charIndex, int[][] pos) {
    for (int i = 0; i < pos.length; i++) {
        if (pos[i][0] == charIndex) {
            return "[";
        }
        if (pos[i][1] == charIndex) {
            return "]";
        }
    }
    return "";
}

public String decorate(String text, int[][] pos) {
    final StringBuffer sb = new StringBuffer();

    for (int charIndex=0; charIndex < text.length(); charIndex++) {
        sb.append(getDecorator(charIndex, pos));
        sb.append(text.charAt(charIndex));
    }

    return sb.toString();
}

}
