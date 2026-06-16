package com.sorald;
import java.io.*;

public class WriteData {
     public static void main(String[] args) {
         File file = null;
         PrintWriter output = null;

        try
        {
            file = new File("scores.txt");
            output = new PrintWriter(file);

            output.print("John T Smith ");
            output.println(90);
            output.print("Eric K Jones ");
            output.println(85);
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
        }
        finally
        {
            //The output not be instanciated if scores.txt was not found.
            if(output != null)
                output.close();
        }
   }
}  

