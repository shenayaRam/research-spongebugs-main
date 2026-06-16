package com.sorald;
public class C395110{
public int OperatorWeight(char st) {
  int weight = -1;
  switch(st)
  {
    case '+':
    case '-':
      weight = 0;
      break;         // you missed this statement
    case '*':
    case '/':
      weight = 1;
  }
  return weight;
}

}
