package com.sorald;
public class TrazenjeBrojeva 
{
public static void main(String args[])
{
    int j=0, k=1;
    for(;k<50;)
    {
        for(int firstLoop=0;firstLoop<3;firstLoop++)
        {
            if((j%2)==0)
            {
                if(j>50)
                {
                    break;
                }
                System.out.println("Number is even: "+j);
                j+=2;

            }
        }

        for(int secondLoop=0;secondLoop<3;secondLoop++)
        {
            if(!((k%2)==0))
            {
                if(k>50)
                {
                    break;
                }
                System.out.println("Number is odd: "+k);
                k+=2;

            }
        }

    }
}
}

