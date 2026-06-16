package com.sorald;
public class C258045{
public String reverseLine(String currLine) {
  String[] splittedLine = currLine.split(" ");
  StringBuilder builder = new StringBuilder("");

  for(int i = splittedLine.length-1; i >= 1; i--) {
       builder.append(splittedLine[i]).append(" ");               
  }

  return builder.toString();

}

}
