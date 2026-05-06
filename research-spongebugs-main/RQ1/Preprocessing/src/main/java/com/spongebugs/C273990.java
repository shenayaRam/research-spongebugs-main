package com.sorald;
public class C273990{
static void amountOfCharsInSentence(String[] args) {
int sum=0;
for (String s: args) {  //now it will not give red line. 
                        // red line is indicated because there is no args inside this method
    sum+=s.length();
}
}

 public static void main(String[] args) {
  amountOfCharsInSentence(args);
 }

}
