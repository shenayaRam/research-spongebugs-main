package com.sorald;
public class C251466{
@interface Example {
  int COLD = -1, WARM = 0, HOT = 1;
  int value() default WARM;
}

}
