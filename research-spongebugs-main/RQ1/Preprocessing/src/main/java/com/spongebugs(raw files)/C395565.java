package com.sorald;
public class C395565{
static int primeNumber(int n){
  int i = 1, factor = 0;
  while(i <= n){
  if(n % i == 0){
  factor++;
  }
  i++;
  }
  if (factor == 2){
  return 1;
  }
   return 0;
  }

}
