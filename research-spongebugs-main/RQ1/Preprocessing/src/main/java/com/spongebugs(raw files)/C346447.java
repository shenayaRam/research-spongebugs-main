package com.sorald;
public class C346447{
public static byte[] decodeHex(final char[] data) {

  final int len = data.length;

  // Handle empty string - omitted for clarity's sake

  final byte[] out = new byte[len >> 1];

  // two characters form the hex value.
  for (int i = 0, j = 0; j < len; i++) {
      int f =  Character.digit(data[j], 16) << 4;
      j++;
      f = f | Character.digit(data[j], 16);
      j++;
      out[i] = (byte) (f & 0xFF);
  }

  return out;
}

}
