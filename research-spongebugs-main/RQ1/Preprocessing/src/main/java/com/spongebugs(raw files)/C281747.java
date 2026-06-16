package com.sorald;
public class C281747{
int headPosition(int numberOfRotate, String val){
   numberOfRotate %= val.length();
   int pos = (val.length() - numberOfRotate)% val.length();       
   return pos;
}

}
