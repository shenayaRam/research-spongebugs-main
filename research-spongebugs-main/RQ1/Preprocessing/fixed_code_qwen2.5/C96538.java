package com.sorald;
public class C96538 {
    // Remove this "String" constructor (CODE_SMELL, major)
    String s1 = new String();
    // Remove this "String" constructor (CODE_SMELL, major)
    String s2 = new String(s1);
}