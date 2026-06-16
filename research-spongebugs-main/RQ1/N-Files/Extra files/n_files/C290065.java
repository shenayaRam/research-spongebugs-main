package com.sorald;
public class C290065{
private static String someMethod() {
    return new String("hello"); 
 // the object "hello"'s reference is pushed on to the stack. Which is then retrieved by the caller method.
}

}
