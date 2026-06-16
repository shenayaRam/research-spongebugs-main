package com.sorald;
public class C401348{
private byte[] removeElements(byte[] data, int fromIndex, int len) {
       String str1 = new String(data).substring(0,fromIndex);
       String str2 = new String(data).substring(fromIndex+len,data.length);
       return (str1+str2).getBytes();
}

}
