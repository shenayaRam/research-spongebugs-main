package com.sorald;

public class ScanNumbersOnly {

    public static void main(String[] args) {
        StringBuilder builder=new StringBuilder();
        int i=0,k=0,counter=0;
        String input="4 h5i dhfg 454hdkjfg dkjfhg iudhfg";
        System.out.println("String="+input);
        String spaceRemover[]=input.split(" ");
        for(String s:spaceRemover){
            builder.append(s);
        }
        input=builder.toString();

        char stringTocharacter[]=input.toCharArray();
        int stringarray[]=new int[stringTocharacter.length];
        for(char s:stringTocharacter){
            int charTonumericvalue=Character.getNumericValue(s);
            if(charTonumericvalue<=9){
                stringarray[i]=charTonumericvalue;
                counter++;
            }
            i++;
        }
        int finallist[]=new int[counter];
        for(int s:stringarray){
            if(s>0){
                finallist[k]=s;
                k++;
            }
        }
        System.out.print("After filtiring string=");
        for(int numberextractor:finallist){
            System.out.print(numberextractor);
        }

    }
}

