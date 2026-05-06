package com.sorald;
public class C368355{
    String str = "1:70:00";
    String[] parts = str.split(":");
    String newFormat = String.format("%02d:%02d", Integer.parseInt(parts[0]), Integer.parseInt(parts[1]));
    // will be: "01:70"

}
