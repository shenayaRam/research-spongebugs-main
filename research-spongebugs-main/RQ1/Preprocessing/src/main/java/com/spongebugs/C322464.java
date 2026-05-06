package com.sorald;
public class C322464{
 public static void main(String[] args) {
    StringBuilder sb = new StringBuilder("");
    for(int i=0;i<10000;i++){
        sb.append(i).append(" ");
    }
    System.out.println(sb.toString().split("\\s").length);
}

}
