package com.sorald;
public class C383696{
public static void main(String[] args) {

String instruments[] = {"cello", "guitar", "violin", "double bass"};

for (int i = 0; i < instruments.length; i++) {
    instruments[i] = instruments[i].replace("a", "");
    System.out.println(instruments[i]); 
    }
}

}
