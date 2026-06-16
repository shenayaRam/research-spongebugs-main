package com.sorald;
public class C22236{
public static void main(String[] args) {
    String alpha = "ABCDEFG1234567890";

      for (int i = 0; i < alpha.length(); i++) {
                char c = alpha.charAt(i);
                int w;
                 if(Character.isDigit(c)){
                     w =Character.digit(c, 10);
                 }else{
                    w = (int)c;
                     w=w-55;
                 }
                 System.out.println(w);
        }
}

}
