package com.sorald;
public class C395111{
public int OperatorWeight(char st) {
  int weight = -1;
  switch(st)
  {
    case '+':
    case '-':
      weight = 0;
      break;
    default:
      weight = 1;
  }
  return weight;
}

}
