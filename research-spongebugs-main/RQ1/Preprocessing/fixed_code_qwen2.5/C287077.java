package com.sorald;

public class C287077 {
// <end issue>

static String prefix(int level) {
    StringBuilder s = new StringBuilder();
    for (int i = 0; i < level; i++) {
        s.append("----");
    }

    return s.toString();
}

}