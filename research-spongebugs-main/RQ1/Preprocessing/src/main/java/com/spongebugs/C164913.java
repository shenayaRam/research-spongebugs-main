package com.sorald;
public class C164913{
public static int countToTen(int last_answer){

   last_answer++;

    if(last_answer < 10){
        return countToTen(last_answer);
    } else {
        return last_answer;
    }
}

}
