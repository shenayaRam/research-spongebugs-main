package com.sorald;
public class C280469{
public static String nRepetitions(String s,int n){
  String output="";
  for ( int x=0; x< s.length(); x++){
         for(int y = 1; y<=n; y++){
             output=output + s.charAt(x);
           }
    }
  return output;
}  

}
