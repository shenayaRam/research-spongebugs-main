package com.sorald;
public class C403260{
public boolean prefixAgain(String str, int n) {
  return (str.indexOf(str.substring(0, n), 1) != -1);
}

}
