package com.sorald;
public class C288708{
public String PerfectRound(String number, int limit){
//        System.out.println(numero);
        String t="";int c=0,e=number.length();
        do {            
            try {
                if(".".equals(String.valueOf(number.charAt(c)))){if(limit==0){break;}e=c+limit+1;}
                t=t+number.charAt(c);
            } catch (Exception je) {
                t=t+"0";
            }
            c++;
//            System.out.println(t);
        } while (c<e);
//        System.out.println(t);
        return t;
    }

}
