package com.sorald;

public class Myprogram2 {

    public static void main(String[] args) 
    {
        String No="407";
        int length_no=No.length();
        char[] S=new char[length_no];
        int[] b = new int[length_no];
        int arm=0;
        for(int i=0;i<length_no;i++)
        {
           S[i]=No.charAt(i);
           b[i]=Character.getNumericValue(S[i]);
           //System.out.print(b[i]);
           arm=arm + (b[i]*b[i]*b[i]);
           System.out.println(arm);
        }
        //System.out.println(" is the number \n now Checking for its Armstrong condition");
        int orgno = Integer.parseInt(No);
        if (orgno==arm)
            System.out.println("YESm its an armstrong");
        else
            System.out.println("\n<<Not an armstrong>>");
            //System.out.println(length_no);
        System.out.println("Original number is  "+orgno);
        System.out.println("Sum of cubes  "+arm);
    }

}

