package com.sorald;
public class C40231{
enum Colour {
   red(933), blue(428770), // etc.
   ;

   int code;
   Colour(int code) {this.code = code;}
   int getCode() {return code;}
}

}
