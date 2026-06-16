package com.sorald;
public class C375589{
public void Foo () {
    int a = 5;
    System.out.println(a);//prints 5
    setA(3);
    System.out.println(a);//prints 3
}

public void setA (int a) {
// Remove this useless assignment to local variable "a". (CODE_SMELL, major)
    a = 3; // Corrected code: a was reassigned to 3
}