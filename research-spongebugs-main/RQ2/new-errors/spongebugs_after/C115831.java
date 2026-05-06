package com.sorald;
   class m
   {
   public static void main(String[] args) 
   {
   String s="AAA"+"\n"+
            "AAA"+"\n"+
            "AAA"+"\n";
   String s1="BBB"+"\n"+
             "BBB"+"\n"+
             "BBB"+"\n";

  String[] gets=s.split("\n");
  String[] gets1=s1.split("\n");
  String concate="";
  for(int i=0;i<3;i++)
  {
    concate=concate+gets[i]+"\t"+gets1[i]+"\n"; 
   }
  System.out.print(concate);           
 }    
}

