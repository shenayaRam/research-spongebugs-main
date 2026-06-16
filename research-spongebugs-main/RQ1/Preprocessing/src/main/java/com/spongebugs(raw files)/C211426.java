package com.sorald;
import java.util.Scanner;
class MyTest2{
public static void main(String args[]){

    Scanner in = new Scanner(System.in);
 int option = 1;
    do{



if (option == 1){
System.out.println("1");
}

else if (option == 2){
System.out.println("2");
}

else if(option == 0){
System.out.println("0");
    break;
}else{
    System.out.println("\n\nWrong Choice\n\n");


  String menu = "\n Please select an option to perform"
    + "\n1 (1) Get all uppercase letters."
    + "\n2 (2) Get every second letter."
    + "\n3 (3) Replace vowels with _ "
    + "\n4 (4) Get a count of all vowels."
    + "\n5 (5) Get position of all vowels."
    + "\n0 (0) To Exit.";
 System.out.println(menu);

option = in.nextInt();



}

}while(option != 0);

}
}

