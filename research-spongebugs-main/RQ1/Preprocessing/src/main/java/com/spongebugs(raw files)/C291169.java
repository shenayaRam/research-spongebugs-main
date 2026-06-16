package com.sorald;
public class C291169{
String modifyString(String str) {
    if(str.contains("(Self)")) {
        str = str.replace("(Self)", "");
        str = str.trim();
    }
    return str;
}

}
