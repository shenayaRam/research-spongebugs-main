package com.sorald;
public class C265212{
private String removeSpecialCharacters(String junkData) {
    junkData = junkData.replaceAll("(\r\n|\n)", "");
    return junkData;
}

}
