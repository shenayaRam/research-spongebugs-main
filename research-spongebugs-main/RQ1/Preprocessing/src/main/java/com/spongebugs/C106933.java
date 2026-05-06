package com.sorald;
public class C106933{
public static String generate(String userId,int index){
  String partialUserId=userId.substring(0,7);
  String idxString=String.format("%03d", index);
  return (partialUserId+idxString);
}

}
