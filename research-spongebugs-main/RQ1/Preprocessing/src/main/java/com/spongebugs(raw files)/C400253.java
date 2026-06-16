package com.sorald;
import java.io.*;
import java.math.*;
class Coin_Toss {
public static void main(String args[])throws Exception {
    InputStreamReader ir = new InputStreamReader(System.in);
    BufferedReader br = new BufferedReader(ir);
    double d, drop, side, s_d, re=1;
    int tries=0, score=0;
    while(re==1) {
        tries++;
        System.out.println("-> Hi, please choose your side\n-> Press 1 for    Head\n-> Press 2 for Tails");
        side=Integer.parseInt(br.readLine());
        drop=Math.random();
        d = Math.round(drop);
        if(d== 0) {
            s_d = 1;
        }
        else {
          s_d = 2;
        }
        if(s_d == side) {
            System.out.println("-> You Won");
            score++;
        }
        else {
            System.out.println("-> You Lose");
        }
        if(s_d==1) {
           System.out.println("->Its Heads");
        }
        else if(s_d==2) {
           System.out.println("-> Its tails");
        }
        System.out.println("-> Press 1 to Toss again \n -> Press 2 to     Quit");
        re=Double.parseDouble(br.readLine());
        if(re==2) {
            System.out.println("You Scored "+score+" out of "+tries);
        }
    }
}
}

