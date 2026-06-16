package com.sorald;
public class C298775{
int exponent(int b, int e){
 if(e==0){//Base case occurs when e=0.
    return (1);
  }
return (b * exponent(b,e-1));
}

}
