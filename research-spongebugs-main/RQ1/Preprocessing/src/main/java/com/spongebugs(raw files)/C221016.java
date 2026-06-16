package com.sorald;
public class C221016{
public String toSafeId(String s) {
     s = s.replaceAll("[^a-zA-Z0-9]+", "-"); // replaces runs of non-valid by '-'
     return s.length() > 0 && Character.isLetter(s.charAt(0)) ? s : "i" + s;
}

}
