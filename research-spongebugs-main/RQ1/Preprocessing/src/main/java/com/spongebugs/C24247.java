package com.sorald;
public class C24247{
String str="<title>Page title1</title>";
int index=str.indexOf("<title>");
int lastIndex=str.indexOf("</title>");
String literal=str.substring(index+5,lastIndex);

}
