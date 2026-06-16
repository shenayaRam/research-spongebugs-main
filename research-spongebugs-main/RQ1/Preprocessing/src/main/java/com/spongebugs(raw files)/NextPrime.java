package com.sorald;
public class NextPrime
{

    int nextPrime(int x)
    {
        int num=x,j;
            for( j=num+1;;j++)
            {
                int count=0;

                    for(int i=1;i<=j;i++)
                    {
                        if(j%i==0)
                        {
                        count++;
                        //System.out.println("entered");
                        }
                        //System.out.println(count);
                    }
                    if(count==2)
                    {
                    System.out.println(" next prime is ");
                    break;
                    }

            }return j;
    }

    public static void main(String args[])
    {
        NextPrime np = new NextPrime();
        int nxtprm = np.nextPrime(9);
        System.out.println(nxtprm);
    }

}

