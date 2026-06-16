package com.sorald;
public class C359943 {
    public String removeDublicate() {
        String str = "||HelpDesk||IT Staff||IT Staff||Admin||Audit||HelpDesk";
        String split[] = str.split("\\|\\|");

        StringBuilder newStr = new StringBuilder();

        for (String s : split) {
            if (!s.isEmpty() && !newStr.contains(s)) {
                newStr.append("||" + s);
            }
        }

        newStr += "||";

        return newStr.toString();
    }
}