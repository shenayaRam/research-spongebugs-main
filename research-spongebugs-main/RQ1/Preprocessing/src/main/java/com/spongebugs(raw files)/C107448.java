package com.sorald;
public class C107448{
public static void main(String args[]) {
    char chararr[] = args[0].toCharArray();
    int num = 0 ;
    boolean isNumber = false;
    for (int i = 0; i < chararr.length;i++) {
        if (Character.isDigit(chararr[i])) {
            isNumber = true;
        }
        else {
            isNumber = false;
            break;
        }

    }
    System.out.println("str is number "+isNumber);
    if (isNumber) {
         num = Integer.parseInt(args[0]);
    }
    System.out.println("number is "+num);
}

}
