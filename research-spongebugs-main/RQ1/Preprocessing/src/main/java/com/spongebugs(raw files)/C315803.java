package com.sorald;
public class C315803{
public static void main(String []args){
    int[] number = {1, 2, 3, 4, 5};


//Convert string to int
int[] values = new int[args.length];
for (int i = 0; i < args.length; i++) {
    values[i] = Integer.parseInt(args[i]);
}

for(int i=0; i<values.length; i++){
    boolean flag=false;
    for(int j=0; j<number.length; j++){

        if(values[i]==number[j]){
            System.out.println("Number is found");
            flag=true;
            break;  // Since we found number hence move out from inner loop
        }

    }
     if(!flag)
          System.out.println("Number is not found");

    }
 }

}
