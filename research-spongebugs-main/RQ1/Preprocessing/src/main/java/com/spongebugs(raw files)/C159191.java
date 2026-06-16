package com.sorald;
public class C159191{
    String fullName = "John Doe";
    String firstName=fullName.substring(0,fullName.indexOf(" "));
    String lastName=fullName.substring(fullName.lastIndexOf(" ")+1);

}
