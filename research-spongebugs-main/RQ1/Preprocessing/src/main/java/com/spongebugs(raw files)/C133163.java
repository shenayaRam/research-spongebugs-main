package com.sorald;
public class C133163{
public interface InterfaceA {

  public void doSomething();
}



public interface InterfaceB {

 public void doSomething();
}



 public interface InterfaceC extends InterfaceA, InterfaceB {

  //same method is declared in InterfaceA and InterfaceB both
  public void doSomething();

 }

}
