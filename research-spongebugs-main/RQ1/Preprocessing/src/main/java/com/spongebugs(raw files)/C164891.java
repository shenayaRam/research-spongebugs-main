package com.sorald;
public class C164891{
public static void main (String [] args)
{
    System.out.println(countToTen(1));    
}

public static int countToTen(int last_answer)
{    
    last_answer++;

    if(last_answer != 10)
    {
        return countToTen(last_answer); //Here was the error
    }

    return  last_answer;
} 

}
