package com.sorald;
public class C183113{
public String getBeforePeriod(String input) {
  int index = input.lastIndexOf('.');
  return index > -1 ? input.substring(0,index) : input;
}

}
