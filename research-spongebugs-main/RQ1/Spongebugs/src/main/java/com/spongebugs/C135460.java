package com.sorald;
public class C135460{
public String altPairs(String str) {
StringBuilder result = new StringBuilder("");
for (int i = 0; i < str.length(); ) {
result.append(str.substring(i, i+1));
i+=4;
}
return result.toString();}

}
