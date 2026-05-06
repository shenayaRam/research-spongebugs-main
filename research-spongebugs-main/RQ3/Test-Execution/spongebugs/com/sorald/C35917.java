package com.sorald;
public class C35917{
public static void getSum(String a) {
    int sum = 0;
    String num = "";
    for(int i = 0; i < a.length(); i++) {
        if(Character.isDigit(a.charAt(i))) {
            num = num + a.charAt(i);
        } else {
            if(!"".equals(num)) {
                sum = sum + Integer.parseInt(num);
                num = "";
            }
        }
    }
    if(!"".equals(num)) {
        sum = sum + Integer.parseInt(num);
    }
    System.out.println(sum);
}

}
