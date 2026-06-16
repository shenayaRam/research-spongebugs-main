package com.sorald;
public class C164905{
public static void main (String [] args){
    countToTen(1);
}

public static void countToTen(int last_answer){

    System.out.println(last_answer);
    last_answer++;

    if(last_answer <= 10){
    countToTen(last_answer);
    }
} 

}
