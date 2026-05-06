package com.sorald;
public class C162464{
public double calculate(int a,int b,String op){
  if("+".equals(op)) // <-- .equals! Not ==
    return a+b;
  else if("-".equals(op))
    return a-b;
  else if("/".equals(op))
    return a/b;
  else if("^".equals(op))
    return Math.pow(a,b);
  else 
    return a*b;
}

}
