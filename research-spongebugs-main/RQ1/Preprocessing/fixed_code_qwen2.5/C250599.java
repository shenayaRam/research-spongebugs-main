package com.sorald;

public class C250599 {
    // <end issue>
    public static int oneTry(CharSequence input) {
        int tail = input.length();
        for (int i = 1; i < input.length(); i++) {
            if (input.charAt(i) == input.charAt(0)) {
                tail = i;
                break;
            }
        }

        int count = 0;

        int head = 0;
        int next = 0;
        int base = 0;
        int two = -1;
        boolean start = false;
        boolean end = false;
        for (int i = tail; i < input.length(); i++) {
            if (input.charAt(i) == input.charAt(next)) {

                count++;

                if (next>0 && !start && input.charAt(i) == input.charAt(0)) {
                    base = 1;
                    start = true;
                }

                if (start) {
                    if (!end && input.charAt(i) == input.charAt(head)) {
                        count = count + base;
                        head++;
                        head = head < tail ? head : 0;
                        if(head == 0) {
                            base++;
                        }
                    } else {
                        end = true;
                    }

                    if(end) {
                        if(two <0 && input.charAt(i) == input.charAt(0)) {
                            two = i;
                        }
                    }
                }

                next++;

                if(i==input.length()-1 && two > 0) {
                    i = two - 1;

                    next = 0;
                    base = 0;
                    two = -1;
                    start = false;
                    end = false;
                    head = 0;
                }

            } else {
                if(two > 0) {
                    i = two - 1;

                    next = 0;
                    base = 0;
                    two = -1;
                    start = false;
                    end = false;
                    head = 0;
                } else {
                    if(end || !start) {
                        if(input.charAt(i) == input.charAt(0)) i--;

                        next = 0;
                        base = 0;
                        two = -1;
                        start = false;
                        end = false;
                        head = 0;
                    } else {
                        i--;

                        next = next - tail;
                        base = base -1;
                        two = -1;
                        start = base==0 ? false : true;
                        end = false;
                        //head = 0;
                    }
                }
            }
        }
        count = count + input.length();
        return count;
    }

}