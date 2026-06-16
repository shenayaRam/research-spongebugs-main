package com.sorald;
public class C370996{
  public static int count7( int n ) {
    return Integer.toString( n )
                  .replaceAll( "[^7]" , "" )
                  .length();
  }

}
