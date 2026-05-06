package com.sorald;
class MultipleReturn {

    private static final String IDENTIY_HASH_OF_RETURN_VAL_IN_CATCH_BLOCK = "Identiy hash of returnVal in catch block: ";
    private static final String ABOUT_TO_RETURN = "About to return :";
    private static final String RETURN_VALUE_IS_NOW = "Return value is now :";
    private static final String IDENTIY_HASH_OF_RETURN_VAL_IN_FINALLY = "Identiy hash of returnVal in finally: ";
    private static final String HARRY = "Harry";
    private static final String IDENTIY_HASH_OF_RETURN_VAL = "Identiy hash of returnVal: ";

  int getInt() {
    int returnVal = 10;

    System.out.println(IDENTIY_HASH_OF_RETURN_VAL + System.identityHashCode(returnVal));
    try {
      String[] students = { HARRY, "Paul" };
      System.out.println(students[5]);
    } catch (Exception e) {
      System.out.println(ABOUT_TO_RETURN + returnVal);
      System.out.println(IDENTIY_HASH_OF_RETURN_VAL_IN_CATCH_BLOCK + System.identityHashCode(returnVal));
      return returnVal;
    } finally {
      returnVal += 10;
      System.out.println(IDENTIY_HASH_OF_RETURN_VAL_IN_FINALLY + System.identityHashCode(returnVal));
      System.out.println(RETURN_VALUE_IS_NOW + returnVal);
    }
    return returnVal;
  }

  StringBuilder getStringBuilder() {
    StringBuilder returnVal = new StringBuilder("10");

    System.out.println(IDENTIY_HASH_OF_RETURN_VAL + System.identityHashCode(returnVal));
    try {
      String[] students = { HARRY, "Paul" };
      System.out.println(students[5]);
    } catch (Exception e) {
      System.out.println(ABOUT_TO_RETURN + returnVal);
      System.out.println(IDENTIY_HASH_OF_RETURN_VAL_IN_CATCH_BLOCK + System.identityHashCode(returnVal));
      return returnVal;
    } finally {
      returnVal.append("10");
      System.out.println(RETURN_VALUE_IS_NOW + returnVal);
      System.out.println(IDENTIY_HASH_OF_RETURN_VAL_IN_FINALLY + System.identityHashCode(returnVal));
    }
    return returnVal;
  }


  static class MutableInteger {
    public int val;

    @Override
    public String toString() {
      return Integer.toString(val);
    }
  }


  MutableInteger getMutableInt() {
    MutableInteger returnVal = new MutableInteger();
    returnVal.val = 10;
    System.out.println(IDENTIY_HASH_OF_RETURN_VAL + System.identityHashCode(returnVal));
    System.out.println(System.identityHashCode(returnVal));
    try {
      String[] students = { HARRY, "Paul" };
      System.out.println(students[5]);
    } catch (Exception e) {
      System.out.println(IDENTIY_HASH_OF_RETURN_VAL_IN_CATCH_BLOCK + System.identityHashCode(returnVal));
      System.out.println(ABOUT_TO_RETURN + returnVal);
      return returnVal;
    } finally {
      returnVal.val += 10;
      System.out.println(IDENTIY_HASH_OF_RETURN_VAL_IN_FINALLY + System.identityHashCode(returnVal));
      System.out.println(RETURN_VALUE_IS_NOW + returnVal);
    }
    return returnVal;
  }  

  public static void main(String args[]) {
    MultipleReturn var = new MultipleReturn();
    System.out.println("In Main:" + var.getInt());
    System.out.println();
    System.out.println("In Main:" + var.getStringBuilder());
    System.out.println();
    System.out.println(var.getMutableInt());
  }
}

