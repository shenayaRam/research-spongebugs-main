package com.sorald;
import java.util.*;
import java.io.*;
class ASC{
public static boolean chkprim(int no){
    for(int i=2;i<no;i++){
        if(no%i==0)
        return false;
    }
    return true;
}
public static void main(String args[])throws IOException{
    int n;
    Scanner sc=new Scanner(System.in);

    System.out.println("Enter no. of values");
    n=sc.nextInt();
    BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
    int i=1;
    String arr[]=new String[n];
    while(i<=n){
        System.out.println("Enter the word:-");
        String st=br.readLine();
        arr[i-1]=st;
        i++;
    }

    for(i=0;i<n;i++){
        String str=arr[i];
        for(int j=0;j<str.length();j++){
            int num=(int)str.charAt(j);
            if(chkprim(num)==false)
            System.out.print(str.charAt(j));
        }
        System.out.println();
    }
}
}

