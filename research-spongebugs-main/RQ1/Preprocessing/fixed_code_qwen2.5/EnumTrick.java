package com.sorald;

import java.util.HashSet;
import java.util.Set;

public class EnumTrick {
  enum MyEnum {
    ENUM_VALUE_1, ENUM_VALUE_2, ENUM_VALUE_3,
  }

  enum MyOtherEnum {

    OTHER_ENUM_VALUE_1(MyEnum.ENUM_VALUE_3), 
    OTHER_ENUM_VALUE_2(MyEnum.ENUM_VALUE_1),
    OTHER_ENUM_VALUE_3(MyEnum.ENUM_VALUE_2), 
    OTHER_ENUM_VALUE_4(MyEnum.ENUM_VALUE_2);

    private MyEnum pair;

    public MyOtherEnum(MyEnum pair) {
      this.pair = pair;
    }

    static {
      Set<MyEnum> usedEnums = new HashSet<>();
      for (MyOtherEnum moe : MyOtherEnum.values()) {
        if (!usedEnums.add(moe.pair)) {
          throw new IllegalArgumentException("Duplicate value found in MyOtherEnum");
        }
      }
    }
  }

  public static void main(String[] args) {
    MyOtherEnum moe = MyOtherEnum.OTHER_ENUM_VALUE_1;
  }
}