package com.sorald;
public class C379204{
    public static int blackjack(int a,int b){
      if(a>21){return (b<21)?b:0;}else{
      if(b>21){return a;}else{return (a<b)?b:a;} 
      }
      }

}
