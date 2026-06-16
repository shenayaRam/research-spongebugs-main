package com.sorald;
public class C326131{
public static void Print_X (int num) {
    String str;
    for(int i=0;i<num;i++) {
        str="";
        for(int n=0;n<num;n++) str += " ";
        str=str.substring(0,i)+'X'+str.substring(i+1); 
        str=str.substring(0,(num-1)-i)+'X'+str.substring(num-i);
        System.out.println(str);
    }        
}

}
