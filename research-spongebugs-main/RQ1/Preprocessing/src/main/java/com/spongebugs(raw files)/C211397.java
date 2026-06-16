package com.sorald;
public class C211397{
public static void main(String[] args) {
    String[] index = {"a","b","c","d","e","f","g","h","i","j"};

    String str= "ab.a";
    String strNew = str;
    for(int i=0;i<index.length;i++){
        strNew = strNew.replaceAll(index[i], String.valueOf(i));
    }

    System.out.println(Double.parseDouble(strNew));
}

}
