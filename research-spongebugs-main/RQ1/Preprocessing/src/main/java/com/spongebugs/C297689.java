package com.sorald;
public class C297689{
    String s = "chapterId=c_1&sectionId=s_**24666**";
    int endIndex = s.indexOf("&isHL");
    String answer = s.substring(s.lastIndexOf("s_") + 2,    endIndex == -1 ? s.length() : endIndex);

}
