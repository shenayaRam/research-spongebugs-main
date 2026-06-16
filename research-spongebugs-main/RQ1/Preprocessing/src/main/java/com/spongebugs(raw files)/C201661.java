package com.sorald;
public class C201661{
public static void main(String[] args){
    // TODO code application logic here
  String str = "(test)";
  String replaced= str.replaceAll("\\(", "").replaceAll("\\)", "");
  System.out.println(replaced);


}

}
