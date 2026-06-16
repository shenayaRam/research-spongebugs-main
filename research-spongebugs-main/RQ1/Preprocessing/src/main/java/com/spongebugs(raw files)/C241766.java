package com.sorald;
public class C241766{
    public static String extractPayload(String a,String tag)   
{  
          if(a=="" || a==null )  
          {  
              return a;  
          }  
          String beginTag="<"+tag,endTag="</"+tag+">";  
          int i,j,l;  
          i=a.indexOf(beginTag);  
          l=endTag.length();  
          j=a.indexOf(endTag);  
          if(i>=0 && i<j)  
          {  
             a=a.substring(i,j+l);  
          }  
          return a;  
}  

}
