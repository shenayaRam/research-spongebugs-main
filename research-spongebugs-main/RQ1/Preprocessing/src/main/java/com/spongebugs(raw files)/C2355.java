package com.sorald;
public class C2355{
    public static void main(String[] args) {
    int[][] twoD = new int[][] { { 123, 456, 789 }, { 123, 456, 789 },
            { 123, 456, 789 } };

    StringBuilder sb = new StringBuilder();

    for (int I = 0; I < twoD.length; I++) {
        for (int X = 0; X < twoD[I].length; X++) {
            sb.append("Row " + I);
            sb.append(" Column " + X);
            sb.append(" Value " + twoD[I][X]);
            sb.append("\n");
            System.out.print(sb.toString());
            sb.setLength(0);
        }
    }
}

}
