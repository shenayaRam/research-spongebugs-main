package com.sorald;
public class C358891{
public static String money( int n )
{
  n = n * 100;
  double n1 = n / 100;
  String n2 = String.valueOf(n1);
  return n2;
}

public static String money( double d )
{
  d = Math.round(d*100);
  d = d / 100;
  String d1 = String.valueOf(d);
  return d1;
}

public static String money( String s )
{
 double s1 = Double.parseDouble(s);
 s1 = Math.round(s1*100);
 s1 = s1 / 100;
 String s2 = String.valueOf(s1);
 return s2;
}

public static void main( String[] args )
{
  System.out.println( money( 12.3456 ) );
} 

}
