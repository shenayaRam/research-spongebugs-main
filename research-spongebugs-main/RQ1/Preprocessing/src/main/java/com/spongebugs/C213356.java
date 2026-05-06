package com.sorald;
public class C213356{
private byte[] generateByteArray(String byteArrayStr)
    {
        byte[] result = new byte[byteArrayStr.length() / 2];
        for (int i = 0; i < byteArrayStr.length(); i += 2)
        {       
            result[i / 2] = (byte)((Character.digit(byteArrayStr.charAt(i), 16) << 4) + Character.digit(byteArrayStr.charAt(i + 1), 16));               
        }

        return result;
    }

}
