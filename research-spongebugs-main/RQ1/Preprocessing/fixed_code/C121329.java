package com.sorald;

private Class INSTANCE = null;
// <end issue>
public static void addFactoryImpl(Class impl) {
     INSTANCE = impl; 
}