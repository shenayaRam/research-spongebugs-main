package com.sorald;
public class C209379{
public static void main(String[] args) {
    StringBuilder sb = null;

    for (int i = 0; i < 5; i++) {
        sb = new StringBuilder(); 
        for (int j = 0; j <= 5; j++) {
            sb.append("# ");
        }
        System.out.println(sb.toString());
    }
}

}
