package com.sorald;
public class C364802{
public static void main(String[] args) {
    for (int i = 0; i < 3; i++) {
        new Thread() {
            public void run() {
                for(int y=0;y<1000;y++)
                 {
                      System.out.println(y);
                 }
            };
        }.start();
    }
}

}
