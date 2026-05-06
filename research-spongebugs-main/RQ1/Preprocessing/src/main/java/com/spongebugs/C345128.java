package com.sorald;
class Duck
{
 protected String color;
 protected int numLeg;
 protected boolean haveWings;

 public Duck()
 {
  color = "";
  numLeg = 2;
  haveWings = true;
 }

 public void swim()
 {
   //Do something
 }
}


class RubberDuck extends Duck
{
 public RubberDuck()
 {
  color = "yellow";
  numLeg = 0;
  haveWings = true;
 }

 public void swim()
 {
   //Do something
 }
}

