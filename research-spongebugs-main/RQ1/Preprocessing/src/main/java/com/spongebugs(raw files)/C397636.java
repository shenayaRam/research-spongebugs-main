package com.sorald;
class Format1 {
    public static void main(String args[]){
        int r,c;
        for(r=0;r<7;r++)
        {
            for(c=0;c<7;c++){
                if ((r%2==0)&&(c%2==0))
                    System.out.print("*\t");
                else if ((r%2!=0)&&(c%2!=0))
                    System.out.print("*\t");
                else
                    System.out.print("\t");
            }
                System.out.println();
        }
    }
}

