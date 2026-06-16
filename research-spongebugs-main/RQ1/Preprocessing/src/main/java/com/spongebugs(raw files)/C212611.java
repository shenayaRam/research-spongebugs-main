package com.sorald;
public class C212611{
// long to hex
String myStr = Long.toHexString(System.currentTimeMillis());
// hex to long
long myLong= Long.valueOf(myStr, 16);

}
