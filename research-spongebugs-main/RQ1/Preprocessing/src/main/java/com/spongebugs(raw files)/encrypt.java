/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.sorald;


import java.io.FileNotFoundException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
/**
 *
 * @author Alex
 */
public class encrypt {



public static boolean isNumeric(String str)  
{  
    str.contains(str);
  try  
  {  
    double d = Double.parseDouble(str);  
  }  
  catch(NumberFormatException nfe)  
  {  
    return false;  
  }  
  return true;  
}
    public static void main(String[] args) throws FileNotFoundException, IOException {
        // TODO code application logic here
       // ByteVersion("Olagood.docx","e.docx",1);
        //CharVersion("Olagood.docx","e2.docx",0);

        String mycase="caseNumber :", case_cont="case content :";


        BufferedReader reader = new BufferedReader(new FileReader("test.txt"));
        String line = null;
        while ((line = reader.readLine()) != null) {
            //System.out.println(line);
            if(line.contains("case"))
            {
                mycase=mycase+line.replace("case", "").replace(":", "");
            }
            else if(isNumeric(line)==true)
            {
                case_cont=case_cont+line.replaceAll("\\s+","");
            }
        }
        System.out.println(mycase);
        System.out.println(case_cont);
    }
}

