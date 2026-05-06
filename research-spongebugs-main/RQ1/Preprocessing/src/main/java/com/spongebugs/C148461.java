package com.sorald;
public class C148461{
 public static void main(String []args){
     String str="I am a Java Programmer";
     String str1="am";
    int x=find_str(str,str1);
     System.out.println(x);

 }
 public static int find_str(String main,String search)
{

    int i; 
    int found=-1;

    String[] s=main.split(" ");
    for(i=0;i<s.length;i++)
    {
        if(search.equals(s[i]))
        found=i+1;
    }
    return found;
}

}
