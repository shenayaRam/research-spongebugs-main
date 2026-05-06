package com.sorald;
public class C156612{
public static String translation(String temp) {
    int i = 0;
    StringBuilder result = new StringBuilder("");
    while (i <= temp.length() - 3) {
    String triplet = temp.substring(i,i+=3);
        if ("UUU".equals(triplet) || "UUC".equals(triplet))
            result.append('F');
        if ("UUA".equals(triplet) || "UUG".equals(triplet)
                || "CUU".equals(triplet) || "CUC".equals(triplet)
                || "CUA".equals(triplet) || "CUA".equals(triplet)
                || "CUG".equals(triplet))
            result.append('L');
        if ("AUU".equals(triplet) || "AUC".equals(triplet)
                || "AUA".equals(triplet))
            result.append('I');
        if ("AUG".equals(triplet))
            result.append('M');
        if ("GUU".equals(triplet) || "GUC".equals(triplet)
                || "GUA".equals(triplet) || "GUG".equals(triplet))
            result.append('V');
        if ("UCU".equals(triplet) || "UCC".equals(triplet)
                || "UCA".equals(triplet) || "UCG".equals(triplet))
            result.append('S');
        if ("AGA".equals(triplet) || "AGG".equals(triplet))
            result.append('R');
        if ("AGU".equals(triplet) || "AGC".equals(triplet))
            result.append('S');
        if ("UGG".equals(triplet))
            result.append('W');
        if ("UGU".equals(triplet) || "UGC".equals(triplet))
            result.append('C');
        if ("GAA".equals(triplet) || "GAG".equals(triplet))
            result.append('E');
        if ("GAU".equals(triplet) || "GAC".equals(triplet))
            result.append('D');
        if ("AAA".equals(triplet) || "AAG".equals(triplet))
            result.append('K');
        if ("AAU".equals(triplet) || "AAC".equals(triplet))
            result.append('N');
        if ("CAA".equals(triplet) || "CAG".equals(triplet))
            result.append('Q');
        if ("CAU".equals(triplet) || "CAC".equals(triplet))
            result.append('H');
        if ("UAU".equals(triplet) || "UAC".equals(triplet))
            result.append('Y');
        if ("CCG".equals(triplet) || "CCA".equals(triplet)
                || "CCC".equals(triplet) || "CCU".equals(triplet))
            result.append('P');
        if ("ACG".equals(triplet) || "ACA".equals(triplet)
                || "ACC".equals(triplet) || "ACU".equals(triplet))
            result.append('T');
        if ("GCG".equals(triplet) || "GCA".equals(triplet)
                || "GCC".equals(triplet) || "GCU".equals(triplet))
            result.append('A');
        if ("CGG".equals(triplet) || "CGA".equals(triplet)
                || "CGC".equals(triplet) || "CGU".equals(triplet))
            result.append('R');
        if ("GGG".equals(triplet) || "GGA".equals(triplet)
                || "GGC".equals(triplet) || "GGU".equals(triplet))
            result.append('G');
        if ("UAG".equals(triplet) || "UAA".equals(triplet)
                || "UGA".equals(triplet))
            result.append('.');
    }
    return result.toString();
}

}
