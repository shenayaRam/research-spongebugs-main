package com.sorald;
public class C89476{
boolean isInOrder (int [] values) {

    for(int q = 0; q < values.length - 1; q++){

        if (values[q] > values[q+1]) {
          return false; 
        }
   }
   return true;
}

}
