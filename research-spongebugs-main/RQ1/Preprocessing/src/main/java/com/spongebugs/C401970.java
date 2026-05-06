package com.sorald;
public class C401970{
public boolean prefixAgain(String str, int n) {
  int l= str.length();
  String test = str.substring(0,n);
  boolean flag = false;
  str = str.substring(1);
  l= str.length();
  for(int i=0;i<l;i++){
    if((i+n <= l)){
      if((str.substring(i,n+i).equals(test)))
      return true;
    }
  }
  return flag;
}

}
