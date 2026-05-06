package com.sorald;
public class C200483{
public interface Person {
   String getName();
}

public interface MutablePerson extends Person {
   void setName(String name);
}

}
