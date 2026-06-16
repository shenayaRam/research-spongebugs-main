package com.sorald;
public class C58158 {

private C58158() {

}
public static boolean matcher(String lockComb) {
    if(lockComb.length() != 9) {
        System.out.println(lockComb + " is not a valid lock combination!");
        return false;
    }
    boolean isValid = true;

    char[] comb = lockComb.toUpperCase().toCharArray();
    for (int i = 0; i < comb.length; i++) {
        switch (i) {
        case 2:
        case 8:
            isValid = (comb[i] == 'R');
            break;
        case 5:
            isValid = (comb[i] == 'L');
            break;
        default:
            isValid = Character.isDigit(comb[i]);
            break;
        }
        if(isValid == false) break;
    }
    if(isValid) {
        System.out.println(lockComb + " is a valid lock combination!");
    } else {
        System.out.println(lockComb + " is not a valid lock combination!");
    }

    return isValid;
}
}