package com.sorald;
public class C135460 {
public String altPairs(String str) {
String result = "";
for (int i = 0; i < str.length(); ) {
StringBuilder sb = new StringBuilder();
sb.append(str.substring(i, i+1));
result += sb.toString();
i+=4;
}
return result;
}