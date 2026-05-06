package com.sorald;
public class C395091{
/*
Alright here is what we need to do...
Step 1: Get all the 'x' chars into a String.
Step 2: Get all NON 'x' chars into a String.
Step 3 (goal): Concencate (combine) the NON 'x' String first then the 'x' String in that order.
Solution Notes: Instead of using an index variable to go through a String, we could 'substring' off the first char in the String each time, cutting until we are down to the base case, for the sake of showing recursive logic I used an index varible. However on Arrays or any other collection, you need an index varible to access that element ant that spot or (index).
*/
public String endX(String str) {
  //Ternary operator used here...could be written as a full if then else statement.
  //Ternary operator logic: if the length is 0 return "", else return getNonX(str, "", 0) + getX(str, "", 0);
  return (str.length() == 0) ? "" : getNonX(str, "", 0) + getX(str, "", 0);

  //NOTICE in the parts [getNonX(str, "", 0)] and [getX(str, "", 0)] 
  //there is an empty String in the middle, that is there to hold or gather the
  //chars, 'x' or not. We fill those empty Strings up in each recursive helper
}
public String getX(String str, String x, int index) {
  //We are at the end, and if the last char IS an 'x'...

  if(index == str.length() - 1 && str.charAt(index) == 'x'){
  return x + 'x'; //...put that last 'x' on the 'x' String.
  }

  //We are at the end and if the last char IS NOT an 'x'...

  else if(index == str.length() - 1 && str.charAt(index) != 'x'){
  return x; //...just return what we got.
  }    
  //When we see an 'x' but we aren't at the end...

  if(index < str.length() - 1 && str.charAt(index) == 'x'){
  x += 'x'; //...append 'x' to the 'x' String.
  }

  return getX(str, x, index + 1); //recur, moving the index up
}
public String getNonX(String str, String nonX, int index) {
  //We are at the end, and if the last char IS NOT an 'x'...

  if(index == str.length() - 1 && str.charAt(index) != 'x'){
  return (nonX + str.charAt(index)); //...append that char to the 'nonX' String
  }

  //We are at the end and if the last char IS an 'x'...

  else if(index == str.length() - 1 && str.charAt(index) == 'x'){
  return nonX; //...just return what we got.
  }

  //When we see a non 'x' char and we aren't at the end...

  if(index < str.length() - 1 && str.charAt(index) != 'x'){
  nonX += str.charAt(index); //...append that char to the 'nonX' String
  }

  return getNonX(str, nonX, index + 1); //recur, move the index up
}

}
