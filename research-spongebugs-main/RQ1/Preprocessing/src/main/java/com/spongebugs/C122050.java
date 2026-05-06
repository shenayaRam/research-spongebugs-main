package com.sorald;
public class C122050{
interface MyCollection {
    int size();
    default boolean isEmpty() { return size() == 0; }
}

}
