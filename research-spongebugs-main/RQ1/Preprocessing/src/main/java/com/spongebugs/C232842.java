package com.sorald;
public class C232842{
byte b = -104;

byte low_nibble = (byte)(b & 0x0F);
byte high_nibble = (byte)((b >> 4) & 0x0F);

}
