package com.sorald;
import java.util.*;
public class Factorials {
 public static void main(String[] args){
  Scanner sc=new Scanner(System.in);
  int i,num,a,b;
  int c=1;
  System.out.println("Enter the no.= ");
  num=sc.nextInt();
  
  if(num<=0){
      System.out.println("Factorial is not defined for negative numbers.");
  } else {
  	c=num*c;
  }
  System.out.println("Factorial is "+c);
 }
}