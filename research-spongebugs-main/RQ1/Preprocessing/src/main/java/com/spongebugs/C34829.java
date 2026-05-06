package com.sorald;
class TestCurr {

    public static void main(String[] args) {
        String s = null;

        System.out.println("Enter a sentence: ");
        s = "   one   two   three   ";
        System.out.println("|" + s + "|");

        int i = 0;
        int j = 0;

        while (true){
            while (i<s.length() && s.charAt(i)==' ') i++;
            j = i;
            if (i>=s.length()) break;
            while (i<s.length() && s.charAt(i)!=' ') i++;
            System.out.println("Current word is: [" + s.substring(j, i)+ "]");
            System.out.println("Sentence is now: [" + s.substring(i) + "]");
            if (i>=s.length()) break;
        }

    }

}

