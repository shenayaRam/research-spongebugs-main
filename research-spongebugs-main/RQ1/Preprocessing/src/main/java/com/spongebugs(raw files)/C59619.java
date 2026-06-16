package com.sorald;
public class C59619{
boolean safeTrue(Boolean b){
    return b != null && b.booleanValue();
}

boolean safeFalse(Boolean b){
    return b != null && !(b.booleanValue());
}

}
