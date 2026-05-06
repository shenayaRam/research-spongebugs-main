package com.sorald;
public class C114398{
public void getComb(String line)
{
    String words[] = line.split(" ");

    for(int i=0;i<words.length;i++)
    {
        int count=0;   //******* RESET CONT *****//
        String word = "";
        int m=i;
        while(count<5 && m < 10)
        {
            count++;
            word += " "+words[m];
            System.out.println(word);
            m++;
        }
    }
}

}
