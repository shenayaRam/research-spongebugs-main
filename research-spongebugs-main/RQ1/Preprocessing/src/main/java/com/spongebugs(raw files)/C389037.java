package com.sorald;
public class C389037{
void fooBar() {

  final boolean debug = false;
//^^^^^

  if (debug) System.out.println("will this be in the compile if debug is false?");

  // code for the method

}

}
