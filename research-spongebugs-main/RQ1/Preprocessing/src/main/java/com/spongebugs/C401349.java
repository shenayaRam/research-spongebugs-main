package com.sorald;
public class C401349{
private int findStringInByteArray(byte[] mainByte, String str, int fromIndex) {
    String main = new String(mainByte);
    return main.indexOf(str,fromIndex);
}

}
