package com.sorald;
public class C358342{
public static void main(String[] args) {        
    String pptValue = "foo{bar";
    String[] parts = pptValue.split("\\{");
    System.out.println(parts.length);
    for (int i = 0; i < parts.length; i++){
        System.out.println(parts[i]);
    }
}

}
