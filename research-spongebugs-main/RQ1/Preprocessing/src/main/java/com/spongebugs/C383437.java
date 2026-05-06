package com.sorald;
public class C383437{
public String buildRegex(String... nameList) {
    StringBuilder regex = new StringBuilder();
    regex.append("(?i)<img.*?src=[\"'].*?(");
    for (int i = 0; i < nameList.length - 1; i++) {
        regex.append(nameList[i].replaceAll("\\.", "\\\\.")).append("|");
    }
    regex.append(nameList[nameList.length - 1].replaceAll("\\.", "\\\\."));
    regex.append(").*?[\"'].*?>");
    return regex.toString();
}

}
