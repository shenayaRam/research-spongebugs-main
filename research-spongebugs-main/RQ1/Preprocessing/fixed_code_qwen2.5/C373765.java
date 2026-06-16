package com.sorald;
public class C373765{
void setNumber(){
    // Remove this unused "phoneNumber" local variable. (CODE_SMELL, minor)
    String phoneNumber;

    // Remove this useless assignment to local variable "phoneNumber". (CODE_SMELL, major)
    phoneNumber = "4321";
}
}