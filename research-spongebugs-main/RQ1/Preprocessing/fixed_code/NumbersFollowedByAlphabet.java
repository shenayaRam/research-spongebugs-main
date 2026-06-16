<code>
package com.sorald;

import java.util.LinkedList;
import java.util.List;

public class NumbersFollowedByAlphabet {
    public static void main(String[] args) {
        String s = "5N7BS is having a number 33 and 55c";
        char [] ch = s.toCharArray();
        int consecutive = 0;
        List<String> list = new LinkedList<String>();
        String consecutiveNumber = "";
        for(char c : ch) {
            if(Character.isDigit(c)) {
                consecutive++;
                consecutiveNumber += c;
            } else if(c == ' ') || Character.isLetter(c)) {
                if(consecutive >= 2 && c != ' ') {
                    list.add(consecutiveNumber);
                }
                consecutive = 0;
                consecutiveNumber = "";
            }
        }
        System.out.println(list);
    }
}
</code>