package com.sorald;
public class C156592{
static String translation (String rna) {
    StringBuilder sb = new StringBuilder();

    for (int i = 0; i < rna.length() - 2; i++) {
        String triplet = rna.substring(i, i+3);

        switch (triplet) {
        case "UUU":
        case "UUC":
            sb.append("F");
            break;
        case "UUA":
        case "UUG":
        case "CUU":
        case "CUC":
        case "CUA":
        case "CUG":
            sb.append("L");
            break;
        case "AUU":
        case "AUC":
        case "AUA":
            sb.append("I");
            break;
        case "AUG":
            sb.append("M");
            break;
        case "GUU":
        case "GUC":
        case "GUA":
        case "GUG":
            sb.append("V");
            break;
            // and so on
        default:
            // do nothing;
        }           
    }       

    return sb.toString();
}

public static void main(String[] args) {
    System.out.println(translation("UUCGUGAUU"));
}

}
