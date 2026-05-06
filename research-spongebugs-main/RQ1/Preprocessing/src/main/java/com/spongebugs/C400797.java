package com.sorald;
public class C400797{
     byte[] IntTo4ByteArray( int data ) {

        byte[] byteResult = new byte[4];

        byteResult[0] = (byte) ((data & 0xFF000000) >> 24);
        byteResult[1] = (byte) ((data & 0x00FF0000) >> 16);
        byteResult[2] = (byte) ((data & 0x0000FF00) >> 8);
        byteResult[3] = (byte) ((data & 0x000000FF) >> 0);

        return byteResult;
    }

}
