package com.sorald;
public class C301919{
    String input = "FIELD,KEY,0,AREA,2,3,4";
    int indexOfKEY=input.indexOf("KEY");
    int indexOfAREA=input.indexOf("AREA");
    String key[]=input.substring(indexOfKEY+4,indexOfAREA-1).split(",");
    String area[]=input.substring(indexOfAREA+5).split(",");

}
