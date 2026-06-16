package com.sorald;
public class C210309{
public String centsToString(int cents) {
  int dollars = cents / 100;
  cents = cents - (dollars * 100);
  if (cents < 10)  return "$" + dollars + "." + cents + "0";
  return "$" + dollars + "." + cents;
}

}
