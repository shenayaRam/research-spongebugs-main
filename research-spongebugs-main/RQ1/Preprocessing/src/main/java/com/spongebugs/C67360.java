package com.sorald;
public class C67360{
public enum Critter {
  KITTY("KT"),
  PUPPY("PP");

  private String code;
  Critter(String code) {
      this.code = code;
  }

  public String getCode() {
    return this.code;
  }
}

}
