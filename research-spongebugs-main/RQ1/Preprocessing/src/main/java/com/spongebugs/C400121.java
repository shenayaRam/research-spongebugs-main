package com.sorald;
public class C400121{
public boolean sameStarChar(String str){
  int len = str.length();
  for(int x = 1; x < len-1; x++){
    if (str.charAt(x) == '*' && str.charAt(x-1) != str.charAt(x+1)){
      return false;
    }
  }
  return true;
}

}
