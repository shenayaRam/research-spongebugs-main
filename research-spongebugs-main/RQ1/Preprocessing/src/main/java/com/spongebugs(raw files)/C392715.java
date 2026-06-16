package com.sorald;
public class C392715{
public int maxBlock(String str) {
  int len = str.length();
  int temp=(len>0)?1:0;
  int r =0;

  for(int i=1; i<len; i++){   
    if(str.charAt(i) == str.charAt(i-1)){
      temp++;   
    }
    else{
      r = (temp>r)?temp:r;
      temp=1;
    }
  }
  r = (temp>r)?temp:r;
  return r;
}

}
