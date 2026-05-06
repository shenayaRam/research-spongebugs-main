package com.sorald;
 public class act_numTria {

    public static void main(String[] args) {
        int z = 9;
        for (int x = 1; x <= 4; x++) {
            StringBuilder sb = new StringBuilder();
            for (int y = 4; y >= x; y--) {
                sb.append(z--);
            }
            System.out.print(sb.reverse().toString() + "\n");
        }

    }
}

