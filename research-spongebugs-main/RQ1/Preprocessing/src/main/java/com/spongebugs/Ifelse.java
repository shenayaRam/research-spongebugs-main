package com.sorald;
import java.util.Scanner;

public class Ifelse {
public static void main(String[] args) {
int[] a={12,13,14,15,16};
int b;

for(int i=1;i<=a.length;i++)
{
Scanner input = new Scanner(System.in);
System.out.println("Input Number");
b = input.nextInt();

if (b <= a.length) {
System.out.println("Number Found");
break;
}
else {



System.out.println("Number Not Found");
}
}
}
}

